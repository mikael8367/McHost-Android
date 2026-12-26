package mi;

import cf.ii;
import java.time.DateTimeException;
import java.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends ii {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LocalDate f28212f = LocalDate.parse("1900-01-01");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LocalDate f28213e = f28212f;

    @Override // cf.ii
    public final Object A(ni.b bVar) {
        String text = bVar.getText();
        if (text.length() != 2) {
            throw new w("Invalid day (valid range 01..28/31)", new x(bVar, 0));
        }
        try {
            int i4 = Integer.parseInt(text);
            if (i4 < 1 || i4 > 31) {
                throw new w("Invalid day (valid range 01..28/31)", new x(bVar, 0));
            }
            try {
                LocalDate localDateWithDayOfMonth = this.f28213e.withDayOfMonth(i4);
                this.f28213e = localDateWithDayOfMonth;
                return localDateWithDayOfMonth;
            } catch (DateTimeException e10) {
                throw new w(e10.getMessage(), new x(bVar, 0), e10);
            }
        } catch (NumberFormatException e11) {
            throw new w("Invalid day", new x(bVar, 0), e11);
        }
    }

    @Override // cf.ii
    public final /* bridge */ /* synthetic */ Object C() {
        return null;
    }

    @Override // cf.ii
    public final Object S(ni.g gVar) {
        String text = gVar.getText();
        if (text.length() != 2) {
            throw new w("Invalid month (valid range 01..12)", new x(gVar, 0));
        }
        try {
            int i4 = Integer.parseInt(text);
            if (i4 < 1 || i4 > 12) {
                throw new w("Invalid month (valid range 01..12)", new x(gVar, 0));
            }
            LocalDate localDateWithMonth = this.f28213e.withMonth(i4);
            this.f28213e = localDateWithMonth;
            return localDateWithMonth;
        } catch (NumberFormatException e10) {
            throw new w("Invalid month", new x(gVar, 0), e10);
        }
    }

    @Override // cf.ii
    public final Object b(Object obj, Object obj2) {
        LocalDate localDate = (LocalDate) obj2;
        if (((LocalDate) obj) == null) {
            return null;
        }
        return localDate;
    }

    @Override // cf.ii
    public final Object f0(ni.g gVar) {
        String text = gVar.getText();
        if (text.length() != 4) {
            throw new w("Invalid year (valid range 0000..9999)", new x(gVar, 0));
        }
        try {
            LocalDate localDateWithYear = this.f28213e.withYear(Integer.parseInt(text));
            this.f28213e = localDateWithYear;
            return localDateWithYear;
        } catch (NumberFormatException e10) {
            throw new w("Invalid year", new x(gVar, 0), e10);
        }
    }

    @Override // cf.ii
    public final Object i() {
        return this.f28213e;
    }
}
