package com.android.billingclient.api;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class DeveloperProvidedBillingDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f5611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5612b;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5615c;

        public /* synthetic */ Product(JSONObject jSONObject) {
            this.f5613a = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
            this.f5614b = jSONObject.optString("productType");
            String strOptString = jSONObject.optString("offerToken");
            this.f5615c = true == strOptString.isEmpty() ? null : strOptString;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Product)) {
                return false;
            }
            Product product = (Product) obj;
            return this.f5613a.equals(product.getId()) && this.f5614b.equals(product.getType()) && Objects.equals(this.f5615c, product.getOfferToken());
        }

        public String getId() {
            return this.f5613a;
        }

        public String getOfferToken() {
            return this.f5615c;
        }

        public String getType() {
            return this.f5614b;
        }

        public int hashCode() {
            return Objects.hash(this.f5613a, this.f5614b, this.f5615c);
        }

        public String toString() {
            return l.c.n(a4.a.l("{id: ", this.f5613a, ", type: ", this.f5614b, ", offer token: "), this.f5615c, "}");
        }
    }

    public DeveloperProvidedBillingDetails(String str) {
        JSONObject jSONObject = new JSONObject(str);
        this.f5611a = jSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new Product(jSONObjectOptJSONObject));
                }
            }
        }
        this.f5612b = arrayList;
    }

    public String getLinkUri() {
        return this.f5611a.optString("linkUri");
    }

    public String getOriginalExternalTransactionId() {
        String strOptString = this.f5611a.optString("originalExternalTransactionId");
        if (strOptString.isEmpty()) {
            return null;
        }
        return strOptString;
    }

    public List<Product> getProducts() {
        return this.f5612b;
    }
}
