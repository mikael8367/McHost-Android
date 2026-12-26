package androidx.core.graphics.drawable;

import a3.a;
import a3.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f1232k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f1236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f1239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f1240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1241i;
    public String j;

    public IconCompat() {
        this.f1233a = -1;
        this.f1235c = null;
        this.f1236d = null;
        this.f1237e = 0;
        this.f1238f = 0;
        this.f1239g = null;
        this.f1240h = f1232k;
        this.f1241i = null;
    }

    public static IconCompat a(int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f1237e = i4;
        iconCompat.f1234b = "";
        iconCompat.j = "";
        return iconCompat;
    }

    public final int b() {
        int i4 = this.f1233a;
        if (i4 != -1) {
            if (i4 == 2) {
                return this.f1237e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        int i10 = Build.VERSION.SDK_INT;
        Object obj = this.f1234b;
        if (i10 >= 28) {
            return e.f(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e10) {
            Log.e("IconCompat", "Unable to get icon resource", e10);
            return 0;
        } catch (NoSuchMethodException e11) {
            Log.e("IconCompat", "Unable to get icon resource", e11);
            return 0;
        } catch (InvocationTargetException e12) {
            Log.e("IconCompat", "Unable to get icon resource", e12);
            return 0;
        }
    }

    public final int c() {
        int i4 = this.f1233a;
        if (i4 != -1) {
            return i4;
        }
        int i10 = Build.VERSION.SDK_INT;
        Object obj = this.f1234b;
        if (i10 >= 28) {
            return e.m(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e10) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e10);
            return -1;
        } catch (NoSuchMethodException e11) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e11);
            return -1;
        } catch (InvocationTargetException e12) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e12);
            return -1;
        }
    }

    public final Uri d() {
        int i4 = this.f1233a;
        if (i4 != -1) {
            if (i4 == 4 || i4 == 6) {
                return Uri.parse((String) this.f1234b);
            }
            throw new IllegalStateException("called getUri() on " + this);
        }
        int i10 = Build.VERSION.SDK_INT;
        Object obj = this.f1234b;
        if (i10 >= 28) {
            return e.n(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e10) {
            Log.e("IconCompat", "Unable to get icon uri", e10);
            return null;
        } catch (NoSuchMethodException e11) {
            Log.e("IconCompat", "Unable to get icon uri", e11);
            return null;
        } catch (InvocationTargetException e12) {
            Log.e("IconCompat", "Unable to get icon uri", e12);
            return null;
        }
    }

    public final Icon e(Context context) {
        Icon iconCreateWithBitmap;
        int i4 = Build.VERSION.SDK_INT;
        int i10 = this.f1233a;
        String strG = null;
        inputStreamOpenInputStream = null;
        InputStream inputStreamOpenInputStream = null;
        strG = null;
        strG = null;
        switch (i10) {
            case -1:
                return (Icon) this.f1234b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) this.f1234b);
                break;
            case 2:
                if (i10 == -1) {
                    Object obj = this.f1234b;
                    if (i4 >= 28) {
                        strG = e.g(obj);
                    } else {
                        try {
                            strG = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException e10) {
                            Log.e("IconCompat", "Unable to get icon package", e10);
                        } catch (NoSuchMethodException e11) {
                            Log.e("IconCompat", "Unable to get icon package", e11);
                        } catch (InvocationTargetException e12) {
                            Log.e("IconCompat", "Unable to get icon package", e12);
                        }
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + this);
                    }
                    String str = this.j;
                    strG = (str == null || TextUtils.isEmpty(str)) ? ((String) this.f1234b).split(":", -1)[0] : this.j;
                }
                iconCreateWithBitmap = Icon.createWithResource(strG, this.f1237e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) this.f1234b, this.f1237e, this.f1238f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) this.f1234b);
                break;
            case 5:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) this.f1234b);
                break;
            case 6:
                if (i4 >= 30) {
                    iconCreateWithBitmap = a.a(d());
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + d());
                    }
                    Uri uriD = d();
                    String scheme = uriD.getScheme();
                    if (HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT.equals(scheme) || "file".equals(scheme)) {
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriD);
                        } catch (Exception e13) {
                            Log.w("IconCompat", "Unable to load image from URI: " + uriD, e13);
                        }
                        break;
                    } else {
                        try {
                            inputStreamOpenInputStream = new FileInputStream(new File((String) this.f1234b));
                        } catch (FileNotFoundException e14) {
                            Log.w("IconCompat", "Unable to load image from path: " + uriD, e14);
                        }
                    }
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + d());
                    }
                    iconCreateWithBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                }
                break;
        }
        ColorStateList colorStateList = this.f1239g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f1240h;
        if (mode != f1232k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f1233a == -1) {
            return String.valueOf(this.f1234b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f1233a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb2.append(str);
        switch (this.f1233a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f1234b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f1234b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(b())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f1237e);
                if (this.f1238f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f1238f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f1234b);
                break;
        }
        if (this.f1239g != null) {
            sb2.append(" tint=");
            sb2.append(this.f1239g);
        }
        if (this.f1240h != f1232k) {
            sb2.append(" mode=");
            sb2.append(this.f1240h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i4) {
        this.f1235c = null;
        this.f1236d = null;
        this.f1237e = 0;
        this.f1238f = 0;
        this.f1239g = null;
        this.f1240h = f1232k;
        this.f1241i = null;
        this.f1233a = i4;
    }
}
