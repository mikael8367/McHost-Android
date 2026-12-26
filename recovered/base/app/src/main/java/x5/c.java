package x5;

import a6.r;
import android.os.Build;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35337c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(y5.e tracker, int i4) {
        super(tracker);
        this.f35336b = i4;
        switch (i4) {
            case 2:
                m.f(tracker, "tracker");
                super(tracker);
                this.f35337c = 7;
                break;
            case 3:
                m.f(tracker, "tracker");
                super(tracker);
                this.f35337c = 7;
                break;
            case 4:
                m.f(tracker, "tracker");
                super(tracker);
                this.f35337c = 9;
                break;
            default:
                m.f(tracker, "tracker");
                this.f35337c = 6;
                break;
        }
    }

    @Override // x5.d
    public final boolean c(r workSpec) {
        switch (this.f35336b) {
            case 0:
                m.f(workSpec, "workSpec");
                return workSpec.j.f31427c;
            case 1:
                m.f(workSpec, "workSpec");
                return workSpec.j.f31429e;
            case 2:
                m.f(workSpec, "workSpec");
                return workSpec.j.f31425a == 2;
            case 3:
                m.f(workSpec, "workSpec");
                int i4 = workSpec.j.f31425a;
                return i4 == 3 || (Build.VERSION.SDK_INT >= 30 && i4 == 6);
            default:
                m.f(workSpec, "workSpec");
                return workSpec.j.f31430f;
        }
    }

    @Override // x5.b
    public final int d() {
        switch (this.f35336b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.f35337c;
    }

    @Override // x5.b
    public final boolean e(Object obj) {
        boolean zBooleanValue;
        switch (this.f35336b) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                w5.e value = (w5.e) obj;
                m.f(value, "value");
                return (value.f34722a && value.f34723b) ? false : true;
            case 3:
                w5.e value2 = (w5.e) obj;
                m.f(value2, "value");
                return !value2.f34722a || value2.f34724c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(y5.a tracker) {
        super(tracker);
        this.f35336b = 1;
        m.f(tracker, "tracker");
        this.f35337c = 5;
    }
}
