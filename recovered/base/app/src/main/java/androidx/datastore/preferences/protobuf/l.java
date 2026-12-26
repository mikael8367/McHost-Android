package androidx.datastore.preferences.protobuf;

import java.io.File;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class l extends IOException {
    public /* synthetic */ l(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(long j, long j10, int i4, IndexOutOfBoundsException indexOutOfBoundsException, int i10) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat("Pos: " + j + ", limit: " + j10 + ", len: " + i4), indexOutOfBoundsException);
        switch (i10) {
            case 6:
                Locale locale = Locale.US;
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat("Pos: " + j + ", limit: " + j10 + ", len: " + i4), indexOutOfBoundsException);
                break;
            case 9:
                Locale locale2 = Locale.US;
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat("Pos: " + j + ", limit: " + j10 + ", len: " + i4), indexOutOfBoundsException);
                break;
            default:
                Locale locale3 = Locale.US;
                break;
        }
    }

    public l(int i4, int i10, int i11, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sb2 = new StringBuilder("Pos: ");
        sb2.append(i4);
        sb2.append(", limit: ");
        sb2.append(i10);
        sb2.append(", len: ");
        sb2.append(i11);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sb2.toString()), indexOutOfBoundsException);
    }

    public l(File file, File file2, String str) {
        kotlin.jvm.internal.m.f(file, "file");
        StringBuilder sb2 = new StringBuilder(file.toString());
        if (file2 != null) {
            sb2.append(" -> " + file2);
        }
        if (str != null) {
            sb2.append(": ".concat(str));
        }
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        super(string);
    }
}
