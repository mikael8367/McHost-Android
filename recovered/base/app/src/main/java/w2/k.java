package w2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.internal.ads.i0;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f34519a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f34520b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f34521c = new Object();

    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    public static Typeface a(Context context, int i4, TypedValue typedValue, int i10, bi.b bVar, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i4, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i4) + "\" (" + Integer.toHexString(i4) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i11 = typedValue.assetCookie;
            i0 i0Var = x2.e.f35320b;
            Typeface typeface = (Typeface) i0Var.c(x2.e.b(resources, i4, string, i11, i10));
            if (typeface != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new pc.b(10, bVar, typeface));
                }
                typefaceA = typeface;
            } else {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        d dVarF = b.f(resources.getXml(i4), resources);
                        if (dVarF == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (bVar != null) {
                                bVar.a(-3);
                            }
                        } else {
                            typefaceA = x2.e.a(context, dVarF, resources, i4, string, typedValue.assetCookie, i10, bVar, z2);
                        }
                    } else {
                        int i12 = typedValue.assetCookie;
                        Typeface typefaceS = x2.e.f35319a.s(context, resources, i4, string, i10);
                        if (typefaceS != null) {
                            i0Var.d(x2.e.b(resources, i4, string, i12, i10), typefaceS);
                        }
                        if (bVar != null) {
                            if (typefaceS != null) {
                                new Handler(Looper.getMainLooper()).post(new pc.b(10, bVar, typefaceS));
                            } else {
                                bVar.a(-3);
                            }
                        }
                        typefaceA = typefaceS;
                    }
                } catch (IOException e10) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e10);
                    if (bVar != null) {
                        bVar.a(-3);
                    }
                } catch (XmlPullParserException e11) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e11);
                    if (bVar != null) {
                        bVar.a(-3);
                    }
                }
            }
        } else if (bVar != null) {
            bVar.a(-3);
        }
        if (typefaceA != null || bVar != null) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i4) + " could not be retrieved.");
    }
}
