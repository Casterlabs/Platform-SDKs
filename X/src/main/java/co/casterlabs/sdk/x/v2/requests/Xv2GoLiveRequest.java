package co.casterlabs.sdk.x.v2.requests;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;

import co.casterlabs.apiutil.auth.ApiAuthException;
import co.casterlabs.apiutil.web.ApiException;
import co.casterlabs.apiutil.web.AuthenticatedWebRequest;
import co.casterlabs.rakurai.json.annotating.JsonClass;
import co.casterlabs.rakurai.json.element.JsonObject;
import co.casterlabs.sdk.x.Xv2Auth;
import co.casterlabs.sdk.x.v2.types.Xv2Broadcast;
import co.casterlabs.sdk.x.v2.types.Xv2ChatOption;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.Accessors;

@Setter
@Accessors(chain = true, fluent = true)
public class Xv2GoLiveRequest extends AuthenticatedWebRequest<Xv2Broadcast, Xv2Auth> {
    private String sourceId;

    private String title;
    private Xv2ChatOption chatOption = Xv2ChatOption.EVERYONE;
    private boolean shouldNotTweet = false;
    private String locale = null;
    private String liveCategoryId = null;

    public Xv2GoLiveRequest(@NonNull Xv2Auth auth) {
        super(auth);
    }

    @Override
    protected Xv2Broadcast execute() throws ApiException, ApiAuthException, IOException {
        assert this.sourceId != null : "sourceId must be set";

        JsonObject body = new JsonObject()
            .put("source_id", this.sourceId)
            .put("chat_option", this.chatOption.ordinal())
            .put("should_not_tweet", this.shouldNotTweet);

        if (this.title != null) {
            body.put("title", this.title);
        }

        if (this.locale != null) {
            body.put("locale", this.locale);
        }

        if (this.liveCategoryId != null) {
            body.put("live_category_id", this.liveCategoryId);
        }

        String url = "https://api.x.com/2/broadcasts";

        return _ApiHelper.request(
            HttpRequest.newBuilder(URI.create(url))
                .POST(BodyPublishers.ofString(body.toString()))
                .header("Content-Type", "application/json"),
            this.auth,
            ResponseHolder.class
        ).data;
    }

    @JsonClass(exposeAll = true)
    private static class ResponseHolder {
        public final Xv2Broadcast data = null;

    }

}
