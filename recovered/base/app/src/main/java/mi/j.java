package mi;

import cf.ii;
import java.time.LocalTime;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends ii {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LocalTime f28214e = LocalTime.MIN;

    @Override // cf.ii
    public final /* bridge */ /* synthetic */ Object C() {
        return null;
    }

    @Override // cf.ii
    public final Object G(ni.b bVar) {
        String text = bVar.getText();
        if (text.length() != 2) {
            throw new w("Invalid hour (valid range 00..23)", new x(bVar, 0));
        }
        try {
            int i4 = Integer.parseInt(text);
            if (i4 < 0 || i4 > 23) {
                throw new w("Invalid hour (valid range 00..23)", new x(bVar, 0));
            }
            LocalTime localTimeWithHour = this.f28214e.withHour(i4);
            this.f28214e = localTimeWithHour;
            return localTimeWithHour;
        } catch (NumberFormatException e10) {
            throw new w("Invalid hour", new x(bVar, 0), e10);
        }
    }

    @Override // cf.ii
    public final Object O(ni.b bVar) {
        String text = bVar.getText();
        if (text.length() != 2) {
            throw new w("Invalid minutes (valid range 00..59)", new x(bVar, 0));
        }
        try {
            int i4 = Integer.parseInt(text);
            if (i4 < 0 || i4 > 59) {
                throw new w("Invalid minutes (valid range 00..59)", new x(bVar, 0));
            }
            LocalTime localTimeWithMinute = this.f28214e.withMinute(i4);
            this.f28214e = localTimeWithMinute;
            return localTimeWithMinute;
        } catch (NumberFormatException e10) {
            throw new w("Invalid minutes", new x(bVar, 0), e10);
        }
    }

    @Override // cf.ii
    public final Object Z(ni.g gVar) {
        String text = gVar.getText();
        if (text.length() != 2) {
            throw new w("Invalid seconds (valid range 00..59)", new x(gVar, 0));
        }
        try {
            int i4 = Integer.parseInt(text);
            if (i4 < 0 || i4 > 59) {
                throw new w("Invalid seconds (valid range 00..59)", new x(gVar, 0));
            }
            LocalTime localTimeWithSecond = this.f28214e.withSecond(i4);
            this.f28214e = localTimeWithSecond;
            return localTimeWithSecond;
        } catch (NumberFormatException e10) {
            throw new w("Invalid seconds", new x(gVar, 0), e10);
        }
    }

    @Override // cf.ii
    public final Object a0(ni.g gVar) {
        String text = gVar.getText();
        if (text.isEmpty() || text.length() > 9) {
            throw new w("Invalid nanoseconds (valid range 0..999999999)", new x(gVar, 0));
        }
        if (text.length() < 9) {
            text = text + "000000000".substring(text.length());
        }
        try {
            LocalTime localTimeWithNano = this.f28214e.withNano(Integer.parseInt(text));
            this.f28214e = localTimeWithNano;
            return localTimeWithNano;
        } catch (NumberFormatException e10) {
            throw new w("Invalid nanoseconds", new x(gVar, 0), e10);
        }
    }

    @Override // cf.ii
    public final Object b(Object obj, Object obj2) {
        LocalTime localTime = (LocalTime) obj2;
        if (((LocalTime) obj) == null) {
            return null;
        }
        return localTime;
    }

    @Override // cf.ii
    public final Object i() {
        return this.f28214e;
    }
}
