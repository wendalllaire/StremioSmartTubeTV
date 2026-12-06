package tv.stremio.smarttube;

import org.junit.Test;

import static org.junit.Assert.*;

public class UriRouterTest {
    private static final String VIDEO_ID = "aqz-KE-bpKQ";
    private static final String WATCH_URL = "https://www.youtube.com/watch?v=" + VIDEO_ID;

    @Test
    public void acceptsStandardWatchUrlAndNormalizesTarget() {
        UriRouter.Route route = UriRouter.parse(WATCH_URL);

        assertNotNull(route);
        assertEquals(UriRouter.Kind.VIDEO, route.kind);
        assertEquals(VIDEO_ID, route.videoId);
        assertEquals(WATCH_URL, route.targetUrl);
    }

    @Test
    public void acceptsShortsLiveEmbedAndLegacyVideoPaths() {
        assertVideo("https://youtube.com/shorts/" + VIDEO_ID);
        assertVideo("https://youtube.com/live/" + VIDEO_ID);
        assertVideo("https://www.youtube.com/embed/" + VIDEO_ID);
        assertVideo("https://m.youtube.com/v/" + VIDEO_ID);
    }

    @Test
    public void acceptsShortLinksAndSupportedYoutubeHosts() {
        assertVideo("https://youtu.be/" + VIDEO_ID);
        assertVideo("https://www.youtu.be/" + VIDEO_ID);
        assertVideo("http://youtube.com/watch?v=" + VIDEO_ID);
        assertVideo("https://m.youtube.com/watch?feature=share&v=" + VIDEO_ID);
    }

    @Test
    public void acceptsVndYoutubeUri() {
        UriRouter.Route route = UriRouter.parse("vnd.youtube://" + VIDEO_ID);

        assertNotNull(route);
        assertEquals(UriRouter.Kind.VIDEO, route.kind);
        assertEquals(VIDEO_ID, route.videoId);
        assertEquals(WATCH_URL, route.targetUrl);
    }

    @Test
    public void acceptsSearchAndEncodesTheQuerySafely() {
        UriRouter.Route route = UriRouter.parse(
                "https://youtube.com/results?search_query=lofi+music%20mix");

        assertNotNull(route);
        assertEquals(UriRouter.Kind.SEARCH, route.kind);
        assertNull(route.videoId);
        assertEquals(
                "https://www.youtube.com/results?search_query=lofi%20music%20mix",
                route.targetUrl);
    }

    @Test
    public void supportsSearchQueryAliases() {
        assertSearch("https://youtube.com/results?query=jazz");
        assertSearch("https://youtube.com/results?q=classical");
    }

    @Test
    public void rejectsHostsThatOnlyContainYoutubeAsText() {
        assertNull(UriRouter.parse("https://example.com/watch?v=" + VIDEO_ID));
        assertNull(UriRouter.parse("https://youtube.com.evil.example/watch?v=" + VIDEO_ID));
        assertNull(UriRouter.parse("https://notyoutube.com/watch?v=" + VIDEO_ID));
        assertNull(UriRouter.parse("https://evil.youtube.com/watch?v=" + VIDEO_ID));
    }

    @Test
    public void rejectsInvalidIdsUnsupportedPathsAndSchemes() {
        assertNull(UriRouter.parse("https://youtube.com/watch?v=bad"));
        assertNull(UriRouter.parse("https://youtube.com/shorts/too-short"));
        assertNull(UriRouter.parse("https://youtube.com/channel/UC123"));
        assertNull(UriRouter.parse("javascript:alert(1)"));
        assertNull(UriRouter.parse("file:///etc/passwd"));
    }

    @Test
    public void rejectsUserInfoPortsAndMalformedInputs() {
        assertNull(UriRouter.parse("https://user@youtube.com/watch?v=" + VIDEO_ID));
        assertNull(UriRouter.parse("https://youtube.com:8443/watch?v=" + VIDEO_ID));
        assertNull(UriRouter.parse(null));
        assertNull(UriRouter.parse(""));
        assertNull(UriRouter.parse("   "));
        assertNull(UriRouter.parse("https://youtube.com/watch?v=%ZZ"));
    }

    private static void assertVideo(String rawUrl) {
        UriRouter.Route route = UriRouter.parse(rawUrl);

        assertNotNull(rawUrl, route);
        assertEquals(rawUrl, UriRouter.Kind.VIDEO, route.kind);
        assertEquals(rawUrl, VIDEO_ID, route.videoId);
        assertEquals(rawUrl, WATCH_URL, route.targetUrl);
    }

    private static void assertSearch(String rawUrl) {
        UriRouter.Route route = UriRouter.parse(rawUrl);

        assertNotNull(rawUrl, route);
        assertEquals(rawUrl, UriRouter.Kind.SEARCH, route.kind);
        assertNull(rawUrl, route.videoId);
    }
}
