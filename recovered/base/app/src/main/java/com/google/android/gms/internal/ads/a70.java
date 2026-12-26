package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a70 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6163d;

    public /* synthetic */ a70(bs0 bs0Var, qv qvVar, bs0 bs0Var2) {
        this.f6160a = 1;
        this.f6161b = bs0Var;
        this.f6162c = qvVar;
        this.f6163d = bs0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle;
        int i4 = this.f6160a;
        int i10 = 0;
        Object obj = this.f6163d;
        Object obj2 = this.f6161b;
        Object obj3 = this.f6162c;
        switch (i4) {
            case 0:
                b70 b70Var = (b70) obj3;
                Bundle bundle2 = (Bundle) obj;
                Bundle bundle3 = (Bundle) ((bs0) obj2).f6668c.get();
                String str = (String) ((ListenableFuture) ((jt1) b70Var.f6494h).zzb()).get();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15066k8)).booleanValue() && ((z7.b0) b70Var.j).t()) {
                    i10 = 1;
                }
                String str2 = (String) b70Var.f6491e;
                PackageInfo packageInfo = (PackageInfo) b70Var.f6493g;
                ArrayList arrayList = (ArrayList) b70Var.f6492f;
                String str3 = (String) b70Var.f6490d;
                return new qv(bundle3, (a8.a) b70Var.f6488b, (ApplicationInfo) b70Var.f6489c, str3, arrayList, packageInfo, str, str2, null, null, i10, ((rq0) b70Var.f6496k).a(), bundle2);
            case 1:
                rv rvVar = (rv) ((bs0) obj2).f6668c.get();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue() && (bundle = ((qv) obj3).I) != null) {
                    bundle.putLong("get-ad-dictionary-sdkcore-start", rvVar.j);
                    bundle.putLong("get-ad-dictionary-sdkcore-end", rvVar.f12535k);
                }
                return new zh0((JSONObject) ((bs0) obj).f6668c.get(), rvVar);
            case 2:
                on0 on0Var = bo0.j;
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList2 = (ArrayList) obj3;
                int size = arrayList2.size();
                while (i10 < size) {
                    Object obj4 = arrayList2.get(i10);
                    i10++;
                    ListenableFuture listenableFuture = (ListenableFuture) obj4;
                    if (((JSONObject) listenableFuture.get()) != null) {
                        jSONArray.put(listenableFuture.get());
                    }
                }
                String str4 = (String) obj2;
                Bundle bundle4 = (Bundle) obj;
                if (jSONArray.length() != 0) {
                    return new on0(jSONArray.toString(), bundle4, str4);
                }
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15197s5)).booleanValue()) {
                    return new on0(new JSONArray().toString(), bundle4, str4);
                }
                return null;
            default:
                ((f31) obj3).f7849a.a((h01) obj2, null, (byte[]) obj);
                return null;
        }
    }

    public /* synthetic */ a70(Object obj, Object obj2, Cloneable cloneable, int i4) {
        this.f6160a = i4;
        this.f6162c = obj;
        this.f6161b = obj2;
        this.f6163d = cloneable;
    }

    public /* synthetic */ a70(ArrayList arrayList, Bundle bundle, String str) {
        this.f6160a = 2;
        this.f6162c = arrayList;
        this.f6163d = bundle;
        this.f6161b = str;
    }
}
