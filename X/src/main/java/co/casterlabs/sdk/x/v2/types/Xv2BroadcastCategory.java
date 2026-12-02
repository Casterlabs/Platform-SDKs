package co.casterlabs.sdk.x.v2.types;

import org.jetbrains.annotations.Nullable;

import co.casterlabs.rakurai.json.annotating.JsonClass;
import co.casterlabs.rakurai.json.annotating.JsonField;
import lombok.ToString;

@ToString
@JsonClass(exposeAll = true)
public class Xv2BroadcastCategory {
    @JsonField("id")
    public final @Nullable String id = null;

    @JsonField("name")
    public final @Nullable String name = null;

}
