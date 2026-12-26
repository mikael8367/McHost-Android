package okhttp3.internal.connection;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RouteException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IOException f29174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IOException f29175b;

    public RouteException(IOException iOException) {
        super(iOException);
        this.f29174a = iOException;
        this.f29175b = iOException;
    }
}
