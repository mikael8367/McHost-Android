package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ed f8613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dl0 f8614b = new dl0(7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wc f8615c;

    public hd(ed edVar, wc wcVar) {
        this.f8613a = edVar;
        this.f8615c = wcVar;
    }

    public final Optional a() {
        ec ecVar;
        try {
            ArrayDeque arrayDeque = (ArrayDeque) this.f8614b.f7314b;
            if (arrayDeque.isEmpty()) {
                throw new ad();
            }
            yc ycVar = (yc) arrayDeque.pop();
            long j = ycVar.f14831a;
            long j10 = ycVar.f14832b;
            long j11 = ycVar.f14833c;
            ed edVar = this.f8613a;
            if (edVar.f7623b < j10) {
                return Optional.of(ec.f7616d0);
            }
            this.f8615c.b(j);
            if (j11 == 0) {
                while (edVar.f7623b > j10) {
                    edVar.e();
                }
            }
            return Optional.empty();
        } catch (ad unused) {
            ecVar = ec.T;
            return Optional.of(ecVar);
        } catch (bd unused2) {
            ecVar = ec.f7616d0;
            return Optional.of(ecVar);
        } catch (uc e10) {
            e = e10;
            throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
        } catch (vc e11) {
            e = e11;
            throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e);
        }
    }
}
