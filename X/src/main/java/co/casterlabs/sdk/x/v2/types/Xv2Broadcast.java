package co.casterlabs.sdk.x.v2.types;

import java.lang.reflect.Field;

import org.jetbrains.annotations.Nullable;

import co.casterlabs.rakurai.json.annotating.JsonClass;
import co.casterlabs.rakurai.json.annotating.JsonDeserializationMethod;
import co.casterlabs.rakurai.json.annotating.JsonExclude;
import co.casterlabs.rakurai.json.annotating.JsonField;
import co.casterlabs.rakurai.json.element.JsonElement;
import lombok.ToString;

@ToString
@JsonClass(exposeAll = true)
public class Xv2Broadcast {
    @JsonField("id")
    public final @Nullable String id = null;

    @JsonField("broadcast_id")
    public final @Nullable String broadcastId = null;

    @JsonField("media_key")
    public final @Nullable String mediaKey = null;

    /**
     * Known values: NOT_STARTED, RUNNING, TIMED_OUT, ENDED, CANCELED
     */
    @JsonField("state")
    public final @Nullable String state = null;

    @JsonField("title")
    public final @Nullable String title = null;

    @JsonField("twitter_user_id")
    public final @Nullable String twitterUserId = null;

    @JsonField("user_display_name")
    public final @Nullable String userDisplayName = null;

    @JsonField("twitter_username")
    public final @Nullable String twitterUsername = null;

    /**
     * Milliseconds since epoch, returned as a string.
     */
    @JsonField("created_at_ms")
    public final @Nullable String createdAtMs = null;

    /**
     * Milliseconds since epoch, returned as a string.
     */
    @JsonField("updated_at_ms")
    public final @Nullable String updatedAtMs = null;

    /**
     * Milliseconds since epoch, returned as a string.
     */
    @JsonField("start_ms")
    public final @Nullable String startMs = null;

    /**
     * Milliseconds since epoch, returned as a string.
     */
    @JsonField("end_ms")
    public final @Nullable String endMs = null;

    @JsonField("language")
    public final @Nullable String language = null;

    @JsonField("image_url")
    public final @Nullable String imageUrl = null;

    @JsonField("image_url_small")
    public final @Nullable String imageUrlSmall = null;

    @JsonField("tweet_id")
    public final @Nullable String tweetId = null;

    @JsonField("share_url")
    public final @Nullable String shareUrl = null;

    @JsonField("is_locked")
    public final @Nullable Boolean isLocked = null;

    /**
     * Inverse of the create-broadcast request's is_low_latency field.
     */
    @JsonField("is_high_latency")
    public final @Nullable Boolean isHighLatency = null;

    @JsonField("total_watching")
    public final @Nullable String totalWatching = null;

    @JsonField("total_watched")
    public final @Nullable String totalWatched = null;

    @JsonField("available_for_replay")
    public final @Nullable Boolean availableForReplay = null;

    @JsonField("has_moderation")
    public final @Nullable Boolean hasModeration = null;

    @JsonField("live_category_id")
    public final @Nullable String liveCategoryId = null;

    public final @JsonExclude @Nullable Xv2ChatOption chatOption = null;

    @JsonDeserializationMethod("chat_option")
    private void $deserialize_chat_option(JsonElement e) {
        if (!e.isJsonNumber()) {
            return; // Ignore invalid values.
        }

        try {
            Xv2ChatOption value = Xv2ChatOption.values()[e.getAsNumber().intValue()];

            Field field = Xv2Broadcast.class.getDeclaredField("chatOption");
            field.setAccessible(true);
            field.set(this, value);
        } catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException | ArrayIndexOutOfBoundsException ignored) {}
    }

}
