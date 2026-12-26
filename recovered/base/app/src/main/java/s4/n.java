package s4;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.room.p0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import r4.a0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f31949b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(Context context, int i4) {
        super(1);
        this.f31948a = i4;
        this.f31949b = context;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f31948a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                a0 a0VarC = p0.c(this.f31949b);
                LinkedHashMap linkedHashMap = a0VarC.f31284n;
                if (bundle != null) {
                    bundle.setClassLoader(a0VarC.f31272a.getClassLoader());
                    a0VarC.f31275d = bundle.getBundle("android-support-nav:controller:navigatorState");
                    a0VarC.f31276e = bundle.getParcelableArray("android-support-nav:controller:backStack");
                    linkedHashMap.clear();
                    int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
                    int i4 = 0;
                    if (intArray != null && stringArrayList != null) {
                        int length = intArray.length;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < length) {
                            a0VarC.f31283m.put(Integer.valueOf(intArray[i10]), stringArrayList.get(i11));
                            i10++;
                            i11++;
                        }
                    }
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
                    if (stringArrayList2 != null) {
                        int size = stringArrayList2.size();
                        while (i4 < size) {
                            String str = stringArrayList2.get(i4);
                            i4++;
                            String id2 = str;
                            Parcelable[] parcelableArray = bundle.getParcelableArray("android-support-nav:controller:backStackStates:" + id2);
                            if (parcelableArray != null) {
                                kotlin.jvm.internal.m.e(id2, "id");
                                wf.k kVar = new wf.k(parcelableArray.length);
                                kotlin.jvm.internal.b bVarI = kotlin.jvm.internal.m.i(parcelableArray);
                                while (bVarI.hasNext()) {
                                    Parcelable parcelable = (Parcelable) bVarI.next();
                                    kotlin.jvm.internal.m.d(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                                    kVar.addLast((r4.l) parcelable);
                                }
                                linkedHashMap.put(id2, kVar);
                            }
                        }
                    }
                    a0VarC.f31277f = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
                }
                return a0VarC;
            case 1:
                Context it = (Context) obj;
                kotlin.jvm.internal.m.f(it, "it");
                Context context = this.f31949b;
                kotlin.jvm.internal.m.f(context, "context");
                MeasurementManager measurementManager = MeasurementManager.get(context);
                kotlin.jvm.internal.m.e(measurementManager, "get(context)");
                return new x4.b(measurementManager);
            case 2:
                Context it2 = (Context) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                TopicsManager topicsManager = TopicsManager.get(this.f31949b);
                kotlin.jvm.internal.m.e(topicsManager, "get(context)");
                return new y4.e(topicsManager, 0);
            default:
                Context it3 = (Context) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                TopicsManager topicsManager2 = TopicsManager.get(this.f31949b);
                kotlin.jvm.internal.m.e(topicsManager2, "get(context)");
                return new y4.e(topicsManager2, 1);
        }
    }
}
