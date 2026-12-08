package co.casterlabs.sdk.x.v2.requests;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;

import co.casterlabs.apiutil.auth.ApiAuthException;
import co.casterlabs.apiutil.web.ApiException;
import co.casterlabs.apiutil.web.AuthenticatedWebRequest;
import co.casterlabs.rakurai.json.annotating.JsonClass;
import co.casterlabs.sdk.x.Xv2Auth;
import co.casterlabs.sdk.x.v2.types.Xv2Broadcast;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.Accessors;

@Setter
@Accessors(chain = true, fluent = true)
public class Xv2ListBroadcastsRequest extends AuthenticatedWebRequest<Xv2Broadcast[], Xv2Auth> {

    public Xv2ListBroadcastsRequest(@NonNull Xv2Auth auth) {
        super(auth);
    }

    @Override
    protected Xv2Broadcast[] execute() throws ApiException, ApiAuthException, IOException {
        String url = "https://api.x.com/2/broadcasts?broadcast.fields=available_for_replay,broadcast_id,chat_option,created_at_ms,end_ms,height,id,image_url,image_url_medium,image_url_small,is_high_latency,language,live_category_id,media_key,scheduled_end_ms,scheduled_start_ms,share_url,source_id,start_ms,state,title,total_watched,total_watching,tweet_id,twitter_user_id,updated_at_ms,width";

        Xv2Broadcast[] result = _ApiHelper.request(
            HttpRequest.newBuilder(URI.create(url)),
            this.auth,
            ResponseHolder.class
        ).data;

        return result == null ? new Xv2Broadcast[0] : result;
    }

    @JsonClass(exposeAll = true)
    private static class ResponseHolder {
        public final Xv2Broadcast[] data = null;

    }

}
