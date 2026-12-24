package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.VoicemlClient;
import com.voicetel.voiceml.models.CreateSipCredentialListRequest;
import com.voicetel.voiceml.models.CreateSipCredentialRequest;
import com.voicetel.voiceml.models.CreateSipProvisionCodeRequest;
import com.voicetel.voiceml.models.ListPageParams;
import com.voicetel.voiceml.models.ListSipParams;
import com.voicetel.voiceml.models.SipCredential;
import com.voicetel.voiceml.models.SipCredentialList;
import com.voicetel.voiceml.models.SipCredentialListList;
import com.voicetel.voiceml.models.SipCredentialListPage;
import com.voicetel.voiceml.models.SipProvisionCode;
import com.voicetel.voiceml.models.UpdateSipCredentialListRequest;
import com.voicetel.voiceml.models.UpdateSipCredentialRequest;

import java.util.Map;

/** {@code /SIP/CredentialLists} plus per-list /Credentials sub-resource. */
public final class SipCredentialListsResource extends BaseResource {

    public SipCredentialListsResource(Transport transport) {
        super(transport);
    }

    // --- /SIP/CredentialLists CRUD ------------------------------------------

    /**
     * The same list filtered by {@code FriendlyName}.
     *
     * @param params {@code FriendlyName} and paging
     * @return the page
     */
    public SipCredentialListList list(ListSipParams params) {
        Map<String, Object> q = params != null ? params.toQuery() : null;
        return decode(transport.request("GET", accountPath("SIP", "CredentialLists"), q, null), SipCredentialListList.class);
    }

    public SipCredentialListList list(ListPageParams params) {
        Map<String, Object> q = params != null ? params.toQuery() : null;
        return decode(transport.request("GET", accountPath("SIP", "CredentialLists"), q, null),
                SipCredentialListList.class);
    }

    public SipCredentialListList list() { return list((ListPageParams) null); }

    public SipCredentialList create(CreateSipCredentialListRequest body) {
        Map<String, Object> form = body != null ? body.toForm() : null;
        return decode(transport.request("POST", accountPath("SIP", "CredentialLists"), null, form),
                SipCredentialList.class);
    }

    public SipCredentialList fetch(String credentialListSid) {
        return decode(transport.request("GET", accountPath("SIP", "CredentialLists", credentialListSid), null, null),
                SipCredentialList.class);
    }

    public SipCredentialList update(String credentialListSid, UpdateSipCredentialListRequest body) {
        Map<String, Object> form = body != null ? body.toForm() : null;
        return decode(transport.request("POST", accountPath("SIP", "CredentialLists", credentialListSid), null, form),
                SipCredentialList.class);
    }

    public void delete(String credentialListSid) {
        transport.request("DELETE", accountPath("SIP", "CredentialLists", credentialListSid), null, null);
    }

    // --- /SIP/CredentialLists/{Sid}/Credentials sub-resource ---------------

    public SipCredentialListPage listCredentials(String credentialListSid, ListPageParams params) {
        Map<String, Object> q = params != null ? params.toQuery() : null;
        return decode(transport.request("GET",
                accountPath("SIP", "CredentialLists", credentialListSid, "Credentials"), q, null),
                SipCredentialListPage.class);
    }

    public SipCredential createCredential(String credentialListSid, CreateSipCredentialRequest body) {
        Map<String, Object> form = body != null ? body.toForm() : null;
        return decode(transport.request("POST",
                accountPath("SIP", "CredentialLists", credentialListSid, "Credentials"), null, form),
                SipCredential.class);
    }

    public SipCredential fetchCredential(String credentialListSid, String credentialSid) {
        return decode(transport.request("GET",
                accountPath("SIP", "CredentialLists", credentialListSid, "Credentials", credentialSid), null, null),
                SipCredential.class);
    }

    public SipCredential updateCredential(String credentialListSid, String credentialSid, UpdateSipCredentialRequest body) {
        Map<String, Object> form = body != null ? body.toForm() : null;
        return decode(transport.request("POST",
                accountPath("SIP", "CredentialLists", credentialListSid, "Credentials", credentialSid), null, form),
                SipCredential.class);
    }

    public void deleteCredential(String credentialListSid, String credentialSid) {
        transport.request("DELETE",
                accountPath("SIP", "CredentialLists", credentialListSid, "Credentials", credentialSid), null, null);
    }

    /**
     * Mint a single-use 30-day activation code that lets a SIP device configure itself through this
     * VoiceML extension. Use {@link VoicemlClient#withIdempotencyKey(String)} for an optional replay
     * key.
     *
     * @param credentialListSid the parent credential-list SID
     * @param credentialSid the credential SID
     * @param body the required provisioning domain
     * @return the activation code, shown once
     */
    public SipProvisionCode createProvisionCode(String credentialListSid, String credentialSid,
                                                CreateSipProvisionCodeRequest body) {
        Map<String, Object> form = body != null ? body.toForm() : null;
        return decode(transport.request("POST", accountPath("SIP", "CredentialLists", credentialListSid,
                "Credentials", credentialSid, "ProvisionCodes"), null, form), SipProvisionCode.class);
    }

    /**
     * Revoke an unused or previously redeemed activation grant. Unknown, foreign, mismatched and
     * already-revoked grants all produce the canonical 404. Revocation does not rotate the SIP
     * password or disconnect a phone that already redeemed the code.
     *
     * @param credentialListSid the parent credential-list SID
     * @param credentialSid the credential SID
     * @param provisionCodeSid the provisioning grant SID
     */
    public void deleteProvisionCode(String credentialListSid, String credentialSid, String provisionCodeSid) {
        transport.request("DELETE", accountPath("SIP", "CredentialLists", credentialListSid,
                "Credentials", credentialSid, "ProvisionCodes", provisionCodeSid), null, null);
    }
}
