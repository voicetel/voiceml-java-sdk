package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Pager;
import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.models.CreateKeyRequest;
import com.voicetel.voiceml.models.Key;
import com.voicetel.voiceml.models.KeyList;
import com.voicetel.voiceml.models.ListPageParams;
import com.voicetel.voiceml.models.NewKey;
import com.voicetel.voiceml.models.UpdateKeyRequest;

import java.util.Map;

/** {@code /Keys}: API signing keys. */
public final class KeysResource extends BaseResource {

    public KeysResource(Transport transport) {
        super(transport);
    }

    public KeyList list(ListPageParams params) {
        Map<String, Object> query = params != null ? params.toQuery() : null;
        return decode(transport.request("GET", accountPath("Keys"), query, null), KeyList.class);
    }

    public KeyList list() {
        return list(null);
    }

    public Pager<Key> iterate(ListPageParams params) {
        return pager(() -> list(params), KeyList.class, KeyList::getKeys);
    }

    public Pager<Key> iterate() {
        return iterate(null);
    }

    public NewKey create(CreateKeyRequest body) {
        Map<String, Object> form = body != null ? body.toForm() : null;
        return decode(transport.request("POST", accountPath("Keys"), null, form), NewKey.class);
    }

    public Key fetch(String sid) {
        return decode(transport.request("GET", accountPath("Keys", sid), null, null), Key.class);
    }

    public Key update(String sid, UpdateKeyRequest body) {
        Map<String, Object> form = body != null ? body.toForm() : null;
        return decode(transport.request("POST", accountPath("Keys", sid), null, form), Key.class);
    }

    public void delete(String sid) {
        transport.request("DELETE", accountPath("Keys", sid), null, null);
    }
}
