import tv.stremio.smarttube.UriRouter;
public final class RouterSmokeTest {
 private static void check(boolean ok,String name){if(!ok)throw new AssertionError(name);System.out.println("PASS "+name);}
 public static void main(String[] args){
 check(UriRouter.parse("https://youtube.com/watch?v=aqz-KE-bpKQ")!=null,"watch");check(UriRouter.parse("https://youtu.be/aqz-KE-bpKQ")!=null,"short");check(UriRouter.parse("https://youtube.com/shorts/aqz-KE-bpKQ")!=null,"shorts");check(UriRouter.parse("https://youtube.com/live/aqz-KE-bpKQ")!=null,"live");check(UriRouter.parse("vnd.youtube://aqz-KE-bpKQ")!=null,"vnd");check(UriRouter.parse("https://youtube.com/results?search_query=lofi")!=null,"search");check(UriRouter.parse("https://example.com/watch?v=aqz-KE-bpKQ")==null,"foreign host rejected");check(UriRouter.parse("https://youtube.com/watch?v=bad")==null,"bad id rejected");check(UriRouter.parse("javascript:alert(1)")==null,"unsafe scheme rejected");
 }
}
