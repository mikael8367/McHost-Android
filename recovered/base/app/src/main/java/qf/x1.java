package qf;

import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.QueryProductDetailsResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 implements AcknowledgePurchaseResponseListener, BillingClientStateListener, PurchasesResponseListener, ProductDetailsResponseListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f31115c = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f31117b;

    public /* synthetic */ x1() {
        this.f31116a = 6;
    }

    public void a(String serverId) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        vf.g gVar = (vf.g) this.f31117b;
        if (kotlin.jvm.internal.m.a(gVar != null ? (String) gVar.f34445a : null, serverId)) {
            this.f31117b = null;
        }
    }

    @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
    public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        ug.m mVar = (ug.m) this.f31117b;
        if (mVar.isActive()) {
            mVar.resumeWith(billingResult);
        }
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingServiceDisconnected() {
        p2.c(-1, "Billing service disconnected.");
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public void onBillingSetupFinished(BillingResult billingResult) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        List list = p2.A;
        ug.m mVar = (ug.m) this.f31117b;
        if (mVar.isActive()) {
            mVar.resumeWith(billingResult);
        }
    }

    @Override // com.android.billingclient.api.ProductDetailsResponseListener
    public void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryResult) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        kotlin.jvm.internal.m.f(queryResult, "queryResult");
        ug.m mVar = (ug.m) this.f31117b;
        if (mVar.isActive()) {
            if (billingResult.getResponseCode() != 0) {
                mVar.resumeWith(new e3(billingResult, null));
                return;
            }
            List<ProductDetails> productDetailsList = queryResult.getProductDetailsList();
            kotlin.jvm.internal.m.e(productDetailsList, "getProductDetailsList(...)");
            mVar.resumeWith(new e3(billingResult, (ProductDetails) wf.m.m0(productDetailsList)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [wf.t] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
    @Override // com.android.billingclient.api.PurchasesResponseListener
    public void onQueryPurchasesResponse(BillingResult result, List purchases) {
        ArrayList arrayList;
        Object arrayList2;
        switch (this.f31116a) {
            case 2:
                kotlin.jvm.internal.m.f(result, "result");
                kotlin.jvm.internal.m.f(purchases, "purchases");
                ug.m mVar = (ug.m) this.f31117b;
                if (mVar.isActive()) {
                    if (result.getResponseCode() == 0) {
                        arrayList = new ArrayList(wf.n.T(purchases, 10));
                        Iterator it = purchases.iterator();
                        while (it.hasNext()) {
                            Purchase purchase = (Purchase) it.next();
                            kotlin.jvm.internal.m.c(purchase);
                            arrayList.add(t.B(purchase));
                        }
                    } else {
                        arrayList = null;
                    }
                    mVar.resumeWith(arrayList);
                }
                break;
            case 3:
                kotlin.jvm.internal.m.f(result, "result");
                kotlin.jvm.internal.m.f(purchases, "purchases");
                ug.m mVar2 = (ug.m) this.f31117b;
                if (mVar2.isActive()) {
                    if (result.getResponseCode() == 0) {
                        arrayList2 = new ArrayList();
                        for (Object obj : purchases) {
                            Purchase purchase2 = (Purchase) obj;
                            if (purchase2.getPurchaseState() == 1) {
                                List<String> products = purchase2.getProducts();
                                kotlin.jvm.internal.m.e(products, "getProducts(...)");
                                if (!products.isEmpty()) {
                                    Iterator<T> it2 = products.iterator();
                                    while (it2.hasNext()) {
                                        if (p2.B.contains((String) it2.next())) {
                                            arrayList2.add(obj);
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        arrayList2 = wf.t.f35060a;
                    }
                    mVar2.resumeWith(arrayList2);
                }
                break;
            default:
                kotlin.jvm.internal.m.f(result, "billingResult");
                kotlin.jvm.internal.m.f(purchases, "purchases");
                ug.m mVar3 = (ug.m) this.f31117b;
                if (mVar3.isActive()) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : purchases) {
                        if (((Purchase) obj2).getProducts().contains("premium_monthly")) {
                            arrayList3.add(obj2);
                        }
                    }
                    mVar3.resumeWith(new vf.g(result, arrayList3));
                }
                break;
        }
    }

    public /* synthetic */ x1(ug.m mVar, int i4) {
        this.f31116a = i4;
        this.f31117b = mVar;
    }

    public x1(p2 p2Var, ug.m mVar) {
        this.f31116a = 1;
        this.f31117b = mVar;
    }
}
