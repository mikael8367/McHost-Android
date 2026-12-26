package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.ads.gt1;
import com.google.android.gms.internal.ads.lq1;
import com.google.android.gms.internal.ads.mq1;
import com.google.android.gms.internal.consent_sdk.m6;
import com.google.android.gms.internal.measurement.m2;
import com.google.android.gms.internal.measurement.yh;
import com.google.android.gms.internal.play_billing.e3;
import com.google.protobuf.z3;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class c1 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1275b;

    public /* synthetic */ c1(Object obj, int i4) {
        this.f1274a = i4;
        this.f1275b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f1274a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((z0) this.f1275b).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            case 1:
            case 4:
            default:
                return super.add(obj);
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((m6) this.f1275b).put((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                if (contains(entry3)) {
                    return false;
                }
                ((m2) this.f1275b).d((Comparable) entry3.getKey(), entry3.getValue());
                return true;
            case 5:
                Map.Entry entry4 = (Map.Entry) obj;
                if (contains(entry4)) {
                    return false;
                }
                ((e3) this.f1275b).c((Comparable) entry4.getKey(), entry4.getValue());
                return true;
            case 6:
                Map.Entry entry5 = (Map.Entry) obj;
                if (contains(entry5)) {
                    return false;
                }
                ((z3) this.f1275b).put((Comparable) entry5.getKey(), entry5.getValue());
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f1274a) {
            case 0:
                ((z0) this.f1275b).clear();
                break;
            case 1:
            case 4:
            default:
                super.clear();
                break;
            case 2:
                ((m6) this.f1275b).clear();
                break;
            case 3:
                ((m2) this.f1275b).clear();
                break;
            case 5:
                ((e3) this.f1275b).clear();
                break;
            case 6:
                ((z3) this.f1275b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f1274a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((z0) this.f1275b).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                ((mq1) this.f1275b).get(entry2.getKey());
                return entry2.getValue() == null;
            case 2:
                Map.Entry entry3 = (Map.Entry) obj;
                Object obj3 = ((m6) this.f1275b).get(entry3.getKey());
                Object value2 = entry3.getValue();
                if (obj3 != value2) {
                    return obj3 != null && obj3.equals(value2);
                }
                return true;
            case 3:
                Map.Entry entry4 = (Map.Entry) obj;
                Object obj4 = ((m2) this.f1275b).get(entry4.getKey());
                Object value3 = entry4.getValue();
                if (obj4 != value3) {
                    return obj4 != null && obj4.equals(value3);
                }
                return true;
            case 4:
            default:
                return super.contains(obj);
            case 5:
                Map.Entry entry5 = (Map.Entry) obj;
                Object obj5 = ((e3) this.f1275b).get(entry5.getKey());
                Object value4 = entry5.getValue();
                if (obj5 != value4) {
                    return obj5 != null && obj5.equals(value4);
                }
                return true;
            case 6:
                Map.Entry entry6 = (Map.Entry) obj;
                Object obj6 = ((z3) this.f1275b).get(entry6.getKey());
                Object value5 = entry6.getValue();
                return obj6 == value5 || (obj6 != null && obj6.equals(value5));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f1274a) {
            case 0:
                return new b1((z0) this.f1275b, 0);
            case 1:
                mq1 mq1Var = (mq1) this.f1275b;
                mq1Var.d();
                return new lq1(mq1Var);
            case 2:
                return new b1((m6) this.f1275b);
            case 3:
                return new b1((m2) this.f1275b);
            case 4:
                return new gt1(this, 2);
            case 5:
                return new b1((e3) this.f1275b);
            case 6:
                return new b1((z3) this.f1275b, 4);
            default:
                return new q.c((q.e) this.f1275b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f1274a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((z0) this.f1275b).remove(entry.getKey());
                return true;
            case 1:
            case 4:
            default:
                return super.remove(obj);
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((m6) this.f1275b).remove(entry2.getKey());
                return true;
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                if (!contains(entry3)) {
                    return false;
                }
                ((m2) this.f1275b).remove(entry3.getKey());
                return true;
            case 5:
                Map.Entry entry4 = (Map.Entry) obj;
                if (!contains(entry4)) {
                    return false;
                }
                ((e3) this.f1275b).remove(entry4.getKey());
                return true;
            case 6:
                Map.Entry entry5 = (Map.Entry) obj;
                if (!contains(entry5)) {
                    return false;
                }
                ((z3) this.f1275b).remove(entry5.getKey());
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f1274a) {
            case 0:
                return ((z0) this.f1275b).size();
            case 1:
                mq1 mq1Var = (mq1) this.f1275b;
                mq1Var.d();
                return mq1Var.f10675b;
            case 2:
                return ((m6) this.f1275b).size();
            case 3:
                return ((m2) this.f1275b).size();
            case 4:
                return ((yh) this.f1275b).f17837e;
            case 5:
                return ((e3) this.f1275b).size();
            case 6:
                return ((z3) this.f1275b).size();
            default:
                return ((q.e) this.f1275b).f30119c;
        }
    }
}
