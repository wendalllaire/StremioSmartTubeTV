package tv.stremio.smarttube;

import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.regex.Pattern;

/** Strict parser for public YouTube watch/search links. */
public final class UriRouter {
    private static final Pattern VIDEO_ID = Pattern.compile("[A-Za-z0-9_-]{11}");
    private UriRouter() {}
    public enum Kind { VIDEO, SEARCH }
    public static final class Route {
        public final Kind kind; public final String targetUrl; public final String videoId;
        private Route(Kind kind, String targetUrl, String videoId) { this.kind=kind; this.targetUrl=targetUrl; this.videoId=videoId; }
    }
    public static Route parse(String raw) {
        if (raw == null || raw.trim().isEmpty()) return null;
        try {
            URI uri=URI.create(raw.trim()); String scheme=lower(uri.getScheme());
            if (uri.getUserInfo()!=null || uri.getPort()!=-1) return null;
            if ("vnd.youtube".equals(scheme)) { String id=uri.getHost(); return id!=null && VIDEO_ID.matcher(id).matches()?video(id):null; }
            if (!"https".equals(scheme) && !"http".equals(scheme)) return null;
            String host=lower(uri.getHost()); if (!isYoutubeHost(host)) return null;
            String path=uri.getPath()==null?"/":uri.getPath(); String id=null;
            if ("youtu.be".equals(host)||"www.youtu.be".equals(host)) id=firstSegment(path);
            else if ("/watch".equals(path)) id=query(uri.getRawQuery(),"v");
            else if (path.startsWith("/shorts/")) id=firstSegment(path.substring(8));
            else if (path.startsWith("/live/")) id=firstSegment(path.substring(6));
            else if (path.startsWith("/embed/")) id=firstSegment(path.substring(7));
            else if (path.startsWith("/v/")) id=firstSegment(path.substring(3));
            else if ("/results".equals(path)) {
                String q=firstNonEmpty(query(uri.getRawQuery(),"search_query"),query(uri.getRawQuery(),"query"),query(uri.getRawQuery(),"q"));
                if(q==null||q.trim().isEmpty()) return null;
                String enc=URLEncoder.encode(q.trim(),StandardCharsets.UTF_8.name()).replace("+","%20");
                return new Route(Kind.SEARCH,"https://www.youtube.com/results?search_query="+enc,null);
            } else return null;
            return id!=null&&VIDEO_ID.matcher(id).matches()?video(id):null;
        } catch(Exception ignored) { return null; }
    }
    private static Route video(String id){return new Route(Kind.VIDEO,"https://www.youtube.com/watch?v="+id,id);}
    private static boolean isYoutubeHost(String h){return "youtube.com".equals(h)||"www.youtube.com".equals(h)||"m.youtube.com".equals(h)||"youtu.be".equals(h)||"www.youtu.be".equals(h);}
    private static String firstSegment(String p){if(p==null)return null;String s=p.startsWith("/")?p.substring(1):p;int n=s.indexOf('/');return n>=0?s.substring(0,n):s;}
    private static String query(String q,String key){if(q==null)return null;for(String pair:q.split("&")){int n=pair.indexOf('=');String k=n<0?pair:pair.substring(0,n);if(key.equals(decode(k)))return decode(n<0?"":pair.substring(n+1));}return null;}
    private static String decode(String s){return URLDecoder.decode(s,StandardCharsets.UTF_8);}
    private static String firstNonEmpty(String... a){for(String s:a)if(s!=null&&!s.trim().isEmpty())return s;return null;}
    private static String lower(String s){return s==null?"":s.toLowerCase(Locale.ROOT);}
}
