package ph;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Socket f30001m;

    public g0(Socket socket) {
        this.f30001m = socket;
    }

    @Override // ph.e
    public final void k() {
        Socket socket = this.f30001m;
        try {
            socket.close();
        } catch (AssertionError e10) {
            if (!b.f(e10)) {
                throw e10;
            }
            w.f30039a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e10);
        } catch (Exception e11) {
            w.f30039a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e11);
        }
    }

    public final IOException l(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
