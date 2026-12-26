package u6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.a0;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.DeveloperProvidedBillingDetails;
import com.android.billingclient.api.DeveloperProvidedBillingListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.UserChoiceBillingListener;
import com.android.billingclient.api.UserChoiceDetails;
import com.android.billingclient.api.m;
import com.android.billingclient.api.zzc;
import com.android.billingclient.api.zzcy;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.t;
import com.google.android.gms.internal.play_billing.x;
import com.google.android.gms.internal.play_billing.x3;
import com.google.android.gms.internal.play_billing.z;
import d0.g1;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s1.v;
import x9.w0;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33264a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f33267d;

    public b(g1 g1Var, boolean z2) {
        this.f33267d = g1Var;
        this.f33266c = z2;
    }

    public synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f33265b) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f33266c ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f33265b = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void b() {
        z3 z3Var = (z3) this.f33267d;
        z3Var.l0();
        z3Var.h().x();
        z3Var.h().x();
        if (this.f33265b) {
            z3Var.c().J.e("Unregistering connectivity change receiver");
            this.f33265b = false;
            this.f33266c = false;
            try {
                z3Var.H.f35593a.unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                z3Var.c().f35750f.f(e10, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    public synchronized void c(Context context) {
        if (!this.f33265b) {
            x.h("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f33265b = false;
        }
    }

    public void d(Bundle bundle, BillingResult billingResult, int i4, f4 f4Var, long j, boolean z2) {
        g1 g1Var = (g1) this.f33267d;
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                ((v) ((g) g1Var.f19069f)).p(x3.u(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j, z2);
            } else {
                ((v) ((g) g1Var.f19069f)).p(zzcy.zzb(c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i4, billingResult, null, f4Var), j, z2);
            }
        } catch (Throwable unused) {
            x.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        f4 f4Var;
        int i4;
        BillingResult billingResultE;
        int iIntValue;
        int i10 = this.f33264a;
        Object obj = this.f33267d;
        switch (i10) {
            case 0:
                g1 g1Var = (g1) obj;
                String action = intent.getAction();
                int iHashCode = action.hashCode();
                f4 f4Var2 = f4.LOCAL_PURCHASES_UPDATED_ACTION;
                f4 f4Var3 = f4.PURCHASES_UPDATED_ACTION;
                f4 f4Var4 = f4.ALTERNATIVE_BILLING_ACTION;
                if (iHashCode != -1484087650) {
                    if (iHashCode != -337612916) {
                        if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                            f4Var = f4Var4;
                        } else {
                            f4Var = f4.BROADCAST_ACTION_UNSPECIFIED;
                        }
                    } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                        f4Var = f4Var2;
                    } else {
                        f4Var = f4.BROADCAST_ACTION_UNSPECIFIED;
                    }
                } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                    f4Var = f4Var3;
                } else {
                    f4Var = f4.BROADCAST_ACTION_UNSPECIFIED;
                }
                if (f4Var.equals(f4Var2) || f4Var.equals(f4Var4)) {
                    i4 = 2;
                } else {
                    i4 = f4Var.equals(f4Var3) ? 32 : 1;
                }
                Bundle extras = intent.getExtras();
                ArrayList arrayList = null;
                if (extras == null) {
                    x.h("BillingBroadcastManager", "Bundle is null.");
                    g gVar = (g) g1Var.f19069f;
                    BillingResult billingResult = m.f5798h;
                    ((v) gVar).m(zzcy.zzb(c4.NULL_BUNDLE_IN_BROADCAST_RECEIVER, i4, billingResult, null, f4Var));
                    PurchasesUpdatedListener purchasesUpdatedListener = (PurchasesUpdatedListener) g1Var.f19066c;
                    if (purchasesUpdatedListener != null) {
                        purchasesUpdatedListener.onPurchasesUpdated(billingResult, null);
                        return;
                    }
                    return;
                }
                int i11 = 0;
                if (i4 == 2) {
                    int i12 = x.f18143a;
                    BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
                    builderNewBuilder.setResponseCode(x.a(intent.getExtras(), "BillingBroadcastManager"));
                    Bundle extras2 = intent.getExtras();
                    if (extras2 == null) {
                        x.h("BillingBroadcastManager", "Unexpected null bundle received!");
                    } else {
                        Object obj2 = extras2.get("SUB_RESPONSE_CODE");
                        if (obj2 == null) {
                            x.g("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                        } else {
                            if (obj2 instanceof Integer) {
                                iIntValue = ((Integer) obj2).intValue();
                            } else {
                                x.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj2.getClass().getName()));
                            }
                            builderNewBuilder.setOnPurchasesUpdatedSubResponseCode(iIntValue);
                            builderNewBuilder.setDebugMessage(x.f(intent.getExtras(), "BillingBroadcastManager"));
                            billingResultE = builderNewBuilder.build();
                        }
                    }
                    iIntValue = 0;
                    builderNewBuilder.setOnPurchasesUpdatedSubResponseCode(iIntValue);
                    builderNewBuilder.setDebugMessage(x.f(intent.getExtras(), "BillingBroadcastManager"));
                    billingResultE = builderNewBuilder.build();
                } else {
                    billingResultE = x.e(intent, "BillingBroadcastManager");
                }
                long j = extras.getLong("billingClientTransactionId", 0L);
                boolean z2 = extras.getBoolean("wasServiceAutoReconnected", false);
                if (f4Var.equals(f4Var3) || f4Var.equals(f4Var2)) {
                    BillingResult billingResult2 = billingResultE;
                    int i13 = i4;
                    f4 f4Var5 = f4Var;
                    ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    ArrayList arrayList2 = new ArrayList();
                    if (stringArrayList == null || stringArrayList2 == null) {
                        Purchase purchaseJ = x.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
                        if (purchaseJ == null) {
                            x.g("BillingHelper", "Couldn't find single purchase data as well.");
                        } else {
                            arrayList2.add(purchaseJ);
                        }
                        if (billingResult2.getResponseCode() == 0) {
                            ((v) ((g) g1Var.f19069f)).r(zzcy.zzc(i13, f4Var5), j, z2);
                        } else {
                            d(extras, billingResult2, i13, f4Var5, j, z2);
                        }
                        ((PurchasesUpdatedListener) g1Var.f19066c).onPurchasesUpdated(billingResult2, arrayList);
                        return;
                    }
                    x.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
                    while (i11 < stringArrayList.size() && i11 < stringArrayList2.size()) {
                        Purchase purchaseJ2 = x.j(stringArrayList.get(i11), stringArrayList2.get(i11));
                        if (purchaseJ2 != null) {
                            arrayList2.add(purchaseJ2);
                        }
                        i11++;
                    }
                    arrayList = arrayList2;
                    if (billingResult2.getResponseCode() == 0) {
                        ((v) ((g) g1Var.f19069f)).r(zzcy.zzc(i13, f4Var5), j, z2);
                    } else {
                        d(extras, billingResult2, i13, f4Var5, j, z2);
                    }
                    ((PurchasesUpdatedListener) g1Var.f19066c).onPurchasesUpdated(billingResult2, arrayList);
                    return;
                }
                if (f4Var.equals(f4Var4)) {
                    if (billingResultE.getResponseCode() != 0) {
                        BillingResult billingResult3 = billingResultE;
                        d(extras, billingResult3, i4, f4Var, j, z2);
                        PurchasesUpdatedListener purchasesUpdatedListener2 = (PurchasesUpdatedListener) g1Var.f19066c;
                        t tVar = com.google.android.gms.internal.play_billing.v.f18118b;
                        purchasesUpdatedListener2.onPurchasesUpdated(billingResult3, z.f18156e);
                        return;
                    }
                    f4 f4Var6 = f4Var;
                    int i14 = i4;
                    g1Var.getClass();
                    PurchasesUpdatedListener purchasesUpdatedListener3 = (PurchasesUpdatedListener) g1Var.f19066c;
                    g gVar2 = (g) g1Var.f19069f;
                    DeveloperProvidedBillingListener developerProvidedBillingListener = (DeveloperProvidedBillingListener) g1Var.f19068e;
                    UserChoiceBillingListener userChoiceBillingListener = (UserChoiceBillingListener) g1Var.f19067d;
                    if (userChoiceBillingListener == null && developerProvidedBillingListener == null) {
                        x.h("BillingBroadcastManager", "No valid alternative billing listener is registered.");
                        BillingResult billingResult4 = m.f5798h;
                        ((v) gVar2).p(zzcy.zzb(c4.NULL_DEVELOPER_MANAGED_BILLING_LISTENER, i14, billingResult4, null, f4Var6), j, z2);
                        t tVar2 = com.google.android.gms.internal.play_billing.v.f18118b;
                        purchasesUpdatedListener3.onPurchasesUpdated(billingResult4, z.f18156e);
                        return;
                    }
                    String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                    if (string == null) {
                        x.h("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                        BillingResult billingResult5 = m.f5798h;
                        ((v) gVar2).p(zzcy.zzb(c4.MISSING_ALTERNATIVE_BILLING_USER_CHOICE_DATA, i14, billingResult5, null, f4Var6), j, z2);
                        t tVar3 = com.google.android.gms.internal.play_billing.v.f18118b;
                        purchasesUpdatedListener3.onPurchasesUpdated(billingResult5, z.f18156e);
                        return;
                    }
                    try {
                        if (userChoiceBillingListener != null) {
                            userChoiceBillingListener.userSelectedAlternativeBilling(new UserChoiceDetails(string));
                        } else {
                            if (developerProvidedBillingListener == null) {
                                JSONArray jSONArrayOptJSONArray = new JSONObject(string).optJSONArray("products");
                                ArrayList arrayList3 = new ArrayList();
                                if (jSONArrayOptJSONArray == null) {
                                    throw null;
                                }
                                while (i11 < jSONArrayOptJSONArray.length()) {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                                    if (jSONObjectOptJSONObject != null) {
                                        arrayList3.add(new zzc(jSONObjectOptJSONObject));
                                    }
                                    i11++;
                                }
                                throw null;
                            }
                            developerProvidedBillingListener.onUserSelectedDeveloperBilling(new DeveloperProvidedBillingDetails(string));
                        }
                        ((v) gVar2).r(zzcy.zzc(i14, f4Var6), j, z2);
                        return;
                    } catch (JSONException unused) {
                        x.h("BillingBroadcastManager", "Error when parsing invalid user choice data: [" + string + "]");
                        BillingResult billingResult6 = m.f5798h;
                        ((v) gVar2).p(zzcy.zzb(c4.INVALID_ALTERNATIVE_BILLING_USER_CHOICE_DATA, i14, billingResult6, null, f4Var6), j, z2);
                        t tVar4 = com.google.android.gms.internal.play_billing.v.f18118b;
                        purchasesUpdatedListener3.onPurchasesUpdated(billingResult6, z.f18156e);
                        return;
                    }
                }
                return;
            default:
                z3 z3Var = (z3) obj;
                z3Var.l0();
                String action2 = intent.getAction();
                z3Var.c().J.f(action2, "NetworkBroadcastReceiver received action");
                if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action2)) {
                    z3Var.c().E.f(action2, "NetworkBroadcastReceiver received unknown action");
                    return;
                }
                w0 w0Var = z3Var.f35876b;
                z3.T(w0Var);
                boolean zB = w0Var.B();
                if (this.f33266c != zB) {
                    this.f33266c = zB;
                    z3Var.h().H(new a0(this, zB));
                    return;
                }
                return;
        }
    }

    public b(z3 z3Var) {
        w8.z.h(z3Var);
        this.f33267d = z3Var;
    }
}
