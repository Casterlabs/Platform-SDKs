package co.casterlabs.sdk.x.v2.requests;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;

import co.casterlabs.apiutil.auth.ApiAuthException;
import co.casterlabs.apiutil.web.ApiException;
import co.casterlabs.apiutil.web.AuthenticatedWebRequest;
import co.casterlabs.rakurai.json.annotating.JsonClass;
import co.casterlabs.sdk.x.Xv2Auth;
import co.casterlabs.sdk.x.v2.types.Xv2BroadcastCategory;
import lombok.NonNull;

public class Xv2ListBroadcastCategoriesRequest extends AuthenticatedWebRequest<Xv2BroadcastCategory[], Xv2Auth> {

    public Xv2ListBroadcastCategoriesRequest(@NonNull Xv2Auth auth) {
        super(auth);
    }

    @Override
    protected Xv2BroadcastCategory[] execute() throws ApiException, ApiAuthException, IOException {
        String url = "https://api.x.com/2/broadcasts/categories";

        return _ApiHelper.request(
            HttpRequest.newBuilder(URI.create(url)),
            this.auth,
            ResponseHolder.class
        ).data;
    }

    @JsonClass(exposeAll = true)
    private static class ResponseHolder {
        public final Xv2BroadcastCategory[] data = null;

    }

}
