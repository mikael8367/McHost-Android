package x9;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends q1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f35670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f35671d;

    public final long B() {
        z();
        return this.f35670c;
    }

    public final String D() {
        z();
        return this.f35671d;
    }

    @Override // x9.q1
    public final boolean y() {
        Calendar calendar = Calendar.getInstance();
        this.f35670c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        this.f35671d = a4.a.j(new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length()), lowerCase, "-", lowerCase2);
        return false;
    }
}
