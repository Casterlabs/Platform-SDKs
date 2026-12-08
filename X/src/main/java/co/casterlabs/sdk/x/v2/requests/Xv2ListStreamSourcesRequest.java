package co.casterlabs.sdk.x.v2.requests;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;

import co.casterlabs.apiutil.auth.ApiAuthException;
import co.casterlabs.apiutil.web.ApiException;
import co.casterlabs.apiutil.web.AuthenticatedWebRequest;
import co.casterlabs.rakurai.json.annotating.JsonClass;
import co.casterlabs.sdk.x.Xv2Auth;
import co.casterlabs.sdk.x.v2.types.Xv2StreamSource;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.Accessors;

@Setter
@Accessors(chain = true, fluent = true)
public class Xv2ListStreamSourcesRequest extends AuthenticatedWebRequest<Xv2StreamSource[], Xv2Auth> {

    public Xv2ListStreamSourcesRequest(@NonNull Xv2Auth auth) {
        super(auth);
    }

    @Override
    protected Xv2StreamSource[] execute() throws ApiException, ApiAuthException, IOException {
        String url = "https://api.x.com/2/sources";

        Xv2StreamSource[] result = _ApiHelper.request(
            HttpRequest.newBuilder(URI.create(url)),
            this.auth,
            ResponseHolder.class
        ).data;

        return result == null ? new Xv2StreamSource[0] : result;
    }

    @JsonClass(exposeAll = true)
    private static class ResponseHolder {
        public final Xv2StreamSource[] data = null;

    }

}
