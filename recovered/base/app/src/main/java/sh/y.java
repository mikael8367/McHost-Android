package sh;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32304b;

    public y(int i4, int i10) {
        this.f32303a = i4;
        this.f32304b = i10;
    }

    @Override // sh.v
    public final void a(ni.a aVar) {
        int i4;
        int i10;
        uh.b bVar = aVar.f28480q;
        int i11 = this.f32303a;
        int i12 = this.f32304b;
        if (i11 == 13) {
            if (i12 != 0) {
                return;
            }
            Arrays.fill(bVar.f33632a, 0, bVar.f33633b, 0);
            bVar.f33633b = 0;
            aVar.f28481r = 0;
            return;
        }
        if (i11 == 23) {
            if (i12 != 1) {
                return;
            }
            aVar.f31656p = System.lineSeparator();
            return;
        }
        if (i11 == 65) {
            if (i12 != 19) {
                return;
            }
            aVar.f31656p = System.lineSeparator();
            return;
        }
        if (i11 == 72) {
            if (i12 != 20) {
                return;
            }
            aVar.f31656p = System.lineSeparator();
            return;
        }
        if (i11 == 76) {
            if (i12 != 21) {
                return;
            }
            aVar.f31656p = System.lineSeparator();
            return;
        }
        if (i11 == 81) {
            if (i12 != 22) {
                return;
            }
            aVar.f31656p = System.lineSeparator();
            return;
        }
        if (i11 == 92) {
            if (i12 != 23) {
                return;
            }
            aVar.f31656p = System.lineSeparator();
            return;
        }
        if (i11 == 94) {
            if (i12 == 24 && (i4 = aVar.f28481r) > 0) {
                aVar.f28481r = i4 - 1;
                return;
            }
            return;
        }
        if (i11 == 96) {
            if (i12 != 25) {
                return;
            }
            aVar.f28481r = bVar.a();
            return;
        }
        if (i11 == 105) {
            if (i12 != 26) {
                return;
            }
            aVar.f31656p = System.lineSeparator();
            return;
        }
        switch (i11) {
            case 37:
                if (i12 == 2) {
                    aVar.b();
                    break;
                }
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                if (i12 == 3) {
                    aVar.b();
                    break;
                }
                break;
            case 39:
                if (i12 == 4) {
                    aVar.b();
                    break;
                }
                break;
            case 40:
                if (i12 == 5) {
                    aVar.b();
                    break;
                }
                break;
            default:
                switch (i11) {
                    case 42:
                        if (i12 == 6) {
                            aVar.b();
                            break;
                        }
                        break;
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                        if (i12 == 7) {
                            aVar.b();
                            break;
                        }
                        break;
                    case 44:
                        if (i12 == 8) {
                            aVar.b();
                            break;
                        }
                        break;
                    case 45:
                        if (i12 == 9) {
                            aVar.b();
                            break;
                        }
                        break;
                    default:
                        switch (i11) {
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                                if (i12 == 10) {
                                    aVar.b();
                                    break;
                                }
                                break;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                                if (i12 == 11) {
                                    aVar.b();
                                    break;
                                }
                                break;
                            case 50:
                                if (i12 == 12) {
                                    aVar.b();
                                    break;
                                }
                                break;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                                if (i12 == 13) {
                                    aVar.b();
                                    break;
                                }
                                break;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                                if (i12 == 14) {
                                    aVar.b();
                                    break;
                                }
                                break;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                                if (i12 == 15) {
                                    aVar.b();
                                    break;
                                }
                                break;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                                if (i12 == 16) {
                                    aVar.f28481r++;
                                    break;
                                }
                                break;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                                if (i12 == 17 && (i10 = aVar.f28481r) > 0) {
                                    aVar.f28481r = i10 - 1;
                                    aVar.b();
                                }
                                break;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                                if (i12 == 18) {
                                    aVar.b();
                                    bVar.b(aVar.f28481r);
                                    aVar.f28481r = 0;
                                    break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // sh.v
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f32303a == yVar.f32303a && this.f32304b == yVar.f32304b;
    }

    public final int hashCode() {
        return cf.v.y(cf.v.P(cf.v.P(cf.v.P(0, 1), this.f32303a), this.f32304b), 3);
    }
}
