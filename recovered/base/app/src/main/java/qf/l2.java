package qf;

import android.util.Log;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.UnfetchedProduct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l2 implements ProductDetailsResponseListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ug.m f30797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p2 f30798b;

    public l2(p2 p2Var, ug.m mVar) {
        this.f30797a = mVar;
        this.f30798b = p2Var;
    }

    @Override // com.android.billingclient.api.ProductDetailsResponseListener
    public final void onProductDetailsResponse(BillingResult result, QueryProductDetailsResult details) {
        List<ProductDetails> productDetailsList;
        Object next;
        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails;
        String priceCurrencyCode;
        kotlin.jvm.internal.m.f(result, "result");
        kotlin.jvm.internal.m.f(details, "details");
        StringBuilder sb2 = new StringBuilder("Shop query status=");
        sb2.append(result.getResponseCode());
        sb2.append(", available=");
        List<ProductDetails> productDetailsList2 = details.getProductDetailsList();
        kotlin.jvm.internal.m.e(productDetailsList2, "getProductDetailsList(...)");
        ArrayList arrayList = new ArrayList(wf.n.T(productDetailsList2, 10));
        Iterator<T> it = productDetailsList2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProductDetails) it.next()).getProductId());
        }
        sb2.append(arrayList);
        sb2.append(", unavailable=");
        List<UnfetchedProduct> unfetchedProductList = details.getUnfetchedProductList();
        kotlin.jvm.internal.m.e(unfetchedProductList, "getUnfetchedProductList(...)");
        ArrayList arrayList2 = new ArrayList(wf.n.T(unfetchedProductList, 10));
        for (UnfetchedProduct unfetchedProduct : unfetchedProductList) {
            arrayList2.add(unfetchedProduct.getProductId() + ':' + unfetchedProduct.getStatusCode());
        }
        sb2.append(arrayList2);
        Log.i("McHostBilling", sb2.toString());
        if (result.getResponseCode() == 0) {
            productDetailsList = details.getProductDetailsList();
            kotlin.jvm.internal.m.e(productDetailsList, "getProductDetailsList(...)");
        } else {
            productDetailsList = wf.t.f35060a;
        }
        Iterator<T> it2 = productDetailsList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!kotlin.jvm.internal.m.a(((ProductDetails) next).getProductId(), "premium_week"));
        ProductDetails productDetails = (ProductDetails) next;
        if (productDetails != null && (oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails()) != null && (priceCurrencyCode = oneTimePurchaseOfferDetails.getPriceCurrencyCode()) != null) {
            String str = sg.k.s0(priceCurrencyCode) ? null : priceCurrencyCode;
            if (str != null) {
                this.f30798b.f30914n = str;
            }
        }
        if (this.f30797a.isActive()) {
            this.f30797a.resumeWith(productDetailsList);
        }
    }
}
