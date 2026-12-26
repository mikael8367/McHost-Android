package com.android.billingclient.api;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class UserChoiceDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f5737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5738b;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5741c;

        public Product(JSONObject jSONObject) {
            this.f5739a = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
            this.f5740b = jSONObject.optString("productType");
            String strOptString = jSONObject.optString("offerToken");
            this.f5741c = true == strOptString.isEmpty() ? null : strOptString;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Product)) {
                return false;
            }
            Product product = (Product) obj;
            return this.f5739a.equals(product.getId()) && this.f5740b.equals(product.getType()) && Objects.equals(this.f5741c, product.getOfferToken());
        }

        public String getId() {
            return this.f5739a;
        }

        public String getOfferToken() {
            return this.f5741c;
        }

        public String getType() {
            return this.f5740b;
        }

        public int hashCode() {
            return Objects.hash(this.f5739a, this.f5740b, this.f5741c);
        }

        public String toString() {
            return l.c.n(a4.a.l("{id: ", this.f5739a, ", type: ", this.f5740b, ", offer token: "), this.f5741c, "}");
        }
    }

    public UserChoiceDetails(String str) {
        JSONObject jSONObject = new JSONObject(str);
        this.f5737a = jSONObject;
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
        this.f5738b = arrayList;
    }

    public String getExternalTransactionToken() {
        return this.f5737a.optString("externalTransactionToken");
    }

    public String getOriginalExternalTransactionId() {
        String strOptString = this.f5737a.optString("originalExternalTransactionId");
        if (strOptString.isEmpty()) {
            return null;
        }
        return strOptString;
    }

    public List<Product> getProducts() {
        return this.f5738b;
    }
}
