package h5;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface a extends Closeable {
    boolean B();

    void D(Object[] objArr);

    void E();

    void G();

    Cursor K(e eVar);

    Cursor N(String str);

    void P();

    Cursor U(e eVar, CancellationSignal cancellationSignal);

    boolean a0();

    int e0(ContentValues contentValues, Object[] objArr);

    boolean g();

    boolean isOpen();

    void j();

    void m();

    void n(String str);

    f r(String str);

    void u();
}
