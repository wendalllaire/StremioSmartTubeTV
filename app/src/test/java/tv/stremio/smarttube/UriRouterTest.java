package tv.stremio.smarttube;
import org.junit.Test;
import static org.junit.Assert.*;
public class UriRouterTest {
 @Test public void acceptsWatch(){UriRouter.Route r=UriRouter.parse("https://www.youtube.com/watch?v=aqz-KE-bpKQ");assertNotNull(r);assertEquals(UriRouter.Kind.VIDEO,r.kind);}
 @Test public void acceptsShortsAndLive(){assertEquals("aqz-KE-bpKQ",UriRouter.parse("https://youtu.be/aqz-KE-bpKQ").videoId);assertEquals("aqz-KE-bpKQ",UriRouter.parse("https://youtube.com/shorts/aqz-KE-bpKQ").videoId);assertEquals("aqz-KE-bpKQ",UriRouter.parse("https://youtube.com/live/aqz-KE-bpKQ").videoId);}
 @Test public void acceptsVnd(){assertEquals("aqz-KE-bpKQ",UriRouter.parse("vnd.youtube://aqz-KE-bpKQ").videoId);}
 @Test public void encodesSearch(){UriRouter.Route r=UriRouter.parse("https://youtube.com/results?search_query=lofi%20music");assertNotNull(r);assertTrue(r.targetUrl.contains("lofi%20music"));}
 @Test public void rejectsUnsafe(){assertNull(UriRouter.parse("https://example.com/watch?v=aqz-KE-bpKQ"));assertNull(UriRouter.parse("https://youtube.com/watch?v=bad"));assertNull(UriRouter.parse("javascript:alert(1)"));}
 @Test public void rejectsUserInfoAndPort(){assertNull(UriRouter.parse("https://user@youtube.com/watch?v=aqz-KE-bpKQ"));assertNull(UriRouter.parse("https://youtube.com:8443/watch?v=aqz-KE-bpKQ"));}
}
