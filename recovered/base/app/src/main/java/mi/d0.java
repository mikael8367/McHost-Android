package mi;

import cf.ii;
import java.time.DateTimeException;
import java.time.ZoneOffset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends ii {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28201f;

    @Override // cf.ii
    public final /* bridge */ /* synthetic */ Object C() {
        return null;
    }

    @Override // cf.ii
    public final Object H(ni.b bVar) {
        try {
            int i4 = Integer.parseInt(bVar.getText());
            if (i4 < -18 || i4 > 18) {
                throw new w("Invalid zone offset hours (valid range -18..+18)", new x(bVar, 0));
            }
            int i10 = this.f28201f;
            if (i4 < 0) {
                i10 = -i10;
            }
            try {
                ZoneOffset zoneOffsetOfHoursMinutes = ZoneOffset.ofHoursMinutes(i4, i10);
                this.f28200e = i4;
                return zoneOffsetOfHoursMinutes;
            } catch (DateTimeException e10) {
                throw new w("Invalid zone offset (valid range -18:00..+18:00)", new x(bVar, 0), e10);
            }
        } catch (NumberFormatException e11) {
            throw new w("Invalid zone offset", new x(bVar, 0), e11);
        }
    }

    @Override // cf.ii
    public final Object P(ni.b bVar) {
        try {
            int i4 = Integer.parseInt(bVar.getText());
            if (i4 < 0 || i4 > 59) {
                throw new w("Invalid zone offset minutes (valid range 0..59)", new x(bVar, 0));
            }
            int i10 = this.f28200e;
            try {
                ZoneOffset zoneOffsetOfHoursMinutes = ZoneOffset.ofHoursMinutes(i10, i10 < 0 ? -i4 : i4);
                this.f28201f = i4;
                return zoneOffsetOfHoursMinutes;
            } catch (DateTimeException e10) {
                throw new w("Invalid zone offset (valid range -18:00..+18:00)", new x(bVar, -4), e10);
            }
        } catch (NumberFormatException e11) {
            throw new w("Invalid zone offset", new x(bVar, 0), e11);
        }
    }

    @Override // cf.ii
    public final Object b(Object obj, Object obj2) {
        ZoneOffset zoneOffset = (ZoneOffset) obj2;
        if (((ZoneOffset) obj) == null) {
            return null;
        }
        return zoneOffset;
    }

    @Override // cf.ii
    public final Object i() {
        int i4 = this.f28200e;
        int i10 = this.f28201f;
        if (i4 < 0) {
            i10 = -i10;
        }
        return ZoneOffset.ofHoursMinutes(i4, i10);
    }
}
