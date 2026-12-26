package w3;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface t0 {
    Object getDefaultValue();

    Object readFrom(InputStream inputStream, ag.c cVar);

    Object writeTo(Object obj, OutputStream outputStream, ag.c cVar);
}
