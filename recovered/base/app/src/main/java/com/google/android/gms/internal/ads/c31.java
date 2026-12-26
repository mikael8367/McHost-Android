package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f6766a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ac1 f6767b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ac1 f6768c = null;

    public final boolean a(gh ghVar) {
        byte[] bArrA = ghVar.z().A().A().a();
        byte[] bArrA2 = ghVar.z().C().a();
        try {
            try {
                if (!this.f6766a.getAndSet(true)) {
                    try {
                        em1.a();
                        String str = new String(s80.B("eyJwcmltYXJ5S2V5SWQiOjMzMTUxOTk4MTksImtleSI6W3sia2V5RGF0YSI6eyJ0eXBlVXJsIjoidHlwZS5nb29nbGVhcGlzLmNvbS9nb29nbGUuY3J5cHRvLnRpbmsuRWNkc2FQdWJsaWNLZXkiLCJ2YWx1ZSI6IkVnWUlBeEFDR0FFYUlRQVNoRGZwOUM5QjcrMU1nMmJQbHJ5WExPOHVScDd6YWZJMldSYURmR1ZqVmlJaEFJNFZzTmVrcCs0bVY0d2toZlhVb3pQZWs5TjgxcUdIK2plNnhjOFpoQkhQIiwia2V5TWF0ZXJpYWxUeXBlIjoiQVNZTU1FVFJJQ19QVUJMSUMifSwic3RhdHVzIjoiRU5BQkxFRCIsImtleUlkIjozMzE1MTk5ODE5LCJvdXRwdXRQcmVmaXhUeXBlIjoiVElOSyJ9XX0=", false));
                        ap0 ap0Var = s80.I;
                        this.f6767b = (ac1) iz.g(str).s(ap0Var, ac1.class);
                        this.f6768c = (ac1) iz.g(new String(s80.B("eyJwcmltYXJ5S2V5SWQiOjMwODI3ODA4ODgsImtleSI6W3sia2V5RGF0YSI6eyJ0eXBlVXJsIjoidHlwZS5nb29nbGVhcGlzLmNvbS9nb29nbGUuY3J5cHRvLnRpbmsuRWNkc2FQdWJsaWNLZXkiLCJ2YWx1ZSI6IkVnWUlBeEFDR0FFYUlRQkEyWW5HaWFpc3pEcGtJcWpjalorUTJ2alFUUldQZjhFcTlkZVlhNFpKa3lJaEFCQWFESTd6QWJkQXVpQmlnOWdHSkJ1VTUzSGg5Z0RCa0t2amswS2tabDhjIiwia2V5TWF0ZXJpYWxUeXBlIjoiQVNZTU1FVFJJQ19QVUJMSUMifSwic3RhdHVzIjoiRU5BQkxFRCIsImtleUlkIjozMDgyNzgwODg4LCJvdXRwdXRQcmVmaXhUeXBlIjoiVElOSyJ9XX0=", false))).s(ap0Var, ac1.class);
                    } catch (Exception e10) {
                        throw new GeneralSecurityException("Failed to verify program", e10);
                    }
                }
                ac1 ac1Var = this.f6767b;
                if (ac1Var == null) {
                    throw new GeneralSecurityException();
                }
                ac1Var.a(bArrA, bArrA2);
                return true;
            } catch (GeneralSecurityException unused) {
                ac1 ac1Var2 = this.f6768c;
                if (ac1Var2 != null) {
                    ac1Var2.a(bArrA, bArrA2);
                    return true;
                }
                return false;
            }
        } catch (GeneralSecurityException unused2) {
            return false;
        }
    }
}
