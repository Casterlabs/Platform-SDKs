package co.casterlabs.sdk.x.v2.requests;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;

import co.casterlabs.apiutil.auth.ApiAuthException;
import co.casterlabs.apiutil.web.ApiException;
import co.casterlabs.apiutil.web.AuthenticatedWebRequest;
import co.casterlabs.rakurai.json.annotating.JsonClass;
import co.casterlabs.rakurai.json.annotating.JsonField;
import co.casterlabs.sdk.x.Xv2Auth;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.Accessors;

@Setter
@Accessors(chain = true, fluent = true)
public class Xv2GetStreamKeyRequest extends AuthenticatedWebRequest<String, Xv2Auth> {
    private String sourceId;

    public Xv2GetStreamKeyRequest(@NonNull Xv2Auth auth) {
        super(auth);
    }

    @Override
    protected String execute() throws ApiException, ApiAuthException, IOException {
        assert this.sourceId != null : "sourceId must be set";

        String url = String.format("https://api.x.com/2/sources/%s/stream_key", this.sourceId);

        return _ApiHelper.request(
            HttpRequest.newBuilder(URI.create(url)),
            this.auth,
            ResponseHolder.class
        ).data.streamKey;
    }

    @JsonClass(exposeAll = true)
    private static class ResponseHolder {
        public final StreamKeyData data = null;

    }

    @JsonClass(exposeAll = true)
    private static class StreamKeyData {
        @JsonField("stream_key")
        public final String streamKey = null;

    }

}
