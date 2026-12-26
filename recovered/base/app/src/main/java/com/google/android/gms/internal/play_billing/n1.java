package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n1 implements f2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n1 f18047b = new n1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n1 f18048c = new n1(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n1 f18049d = new n1(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n1 f18050e = new n1(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n1 f18051f = new n1(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n1 f18052g = new n1(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n1 f18053h = new n1(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n1 f18054i = new n1(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18055a;

    public /* synthetic */ n1(int i4) {
        this.f18055a = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.f2
    public final boolean zza(int i4) {
        f4 f4Var;
        switch (this.f18055a) {
            case 0:
                switch (i4) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        return true;
                    default:
                        return false;
                }
            case 1:
                switch (i4) {
                    default:
                        switch (i4) {
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                            case 36:
                                break;
                            default:
                                return false;
                        }
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        return true;
                }
                break;
            case 2:
                return c4.a(i4) != null;
            case 3:
                if (i4 == 0) {
                    f4Var = f4.BROADCAST_ACTION_UNSPECIFIED;
                } else if (i4 == 1) {
                    f4Var = f4.PURCHASES_UPDATED_ACTION;
                } else if (i4 != 2) {
                    f4Var = i4 != 3 ? null : f4.ALTERNATIVE_BILLING_ACTION;
                } else {
                    f4Var = f4.LOCAL_PURCHASES_UPDATED_ACTION;
                }
                return f4Var != null;
            case 4:
                return i4 == 0 || i4 == 1 || i4 == 2 || i4 == 3;
            case 5:
                switch (i4) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                        return true;
                    case 14:
                    case 15:
                    case 16:
                    default:
                        return false;
                }
            case 6:
                switch (i4) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            default:
                return i4 == 0 || i4 == 1;
        }
    }
}
