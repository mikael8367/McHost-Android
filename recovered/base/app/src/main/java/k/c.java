package k;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import cf.x5;
import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import l.j;
import m.k0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f25159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f25160f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f25161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f25162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f25163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f25164d;

    static {
        Class[] clsArr = {Context.class};
        f25159e = clsArr;
        f25160f = clsArr;
    }

    public c(Context context) {
        super(context);
        this.f25163c = context;
        Object[] objArr = {context};
        this.f25161a = objArr;
        this.f25162b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i4;
        ColorStateList colorStateList;
        int resourceId;
        b bVar = new b(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i4 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z2 = false;
        boolean z8 = false;
        String str = null;
        while (!z2) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i4) {
                if (!z8) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.f25163c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f23521l);
                        bVar.f25135b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        bVar.f25136c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        bVar.f25137d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        bVar.f25138e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        bVar.f25139f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        bVar.f25140g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, i.a.f23522m);
                        bVar.f25142i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        bVar.j = (typedArrayObtainStyledAttributes2.getInt(5, bVar.f25136c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, bVar.f25137d) & 65535);
                        bVar.f25143k = typedArrayObtainStyledAttributes2.getText(7);
                        bVar.f25144l = typedArrayObtainStyledAttributes2.getText(8);
                        bVar.f25145m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        bVar.f25146n = string == null ? (char) 0 : string.charAt(0);
                        bVar.f25147o = typedArrayObtainStyledAttributes2.getInt(16, CodedOutputStream.DEFAULT_BUFFER_SIZE);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        bVar.f25148p = string2 == null ? (char) 0 : string2.charAt(0);
                        bVar.f25149q = typedArrayObtainStyledAttributes2.getInt(20, CodedOutputStream.DEFAULT_BUFFER_SIZE);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            bVar.f25150r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            bVar.f25150r = bVar.f25138e;
                        }
                        bVar.f25151s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        bVar.f25152t = typedArrayObtainStyledAttributes2.getBoolean(4, bVar.f25139f);
                        bVar.f25153u = typedArrayObtainStyledAttributes2.getBoolean(1, bVar.f25140g);
                        bVar.f25154v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        bVar.f25157y = typedArrayObtainStyledAttributes2.getString(12);
                        bVar.f25155w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        bVar.f25156x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z10 = string3 != null;
                        if (z10 && bVar.f25155w == 0 && bVar.f25156x == null) {
                            if (bVar.a(string3, f25160f, this.f25162b) != null) {
                                throw new ClassCastException();
                            }
                        } else if (z10) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar.f25158z = typedArrayObtainStyledAttributes2.getText(17);
                        bVar.A = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            bVar.C = k0.b(typedArrayObtainStyledAttributes2.getInt(19, -1), bVar.C);
                        } else {
                            bVar.C = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = x5.f(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            bVar.B = colorStateList;
                        } else {
                            bVar.B = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        bVar.f25141h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        bVar.f25141h = true;
                        SubMenu subMenuAddSubMenu = bVar.f25134a.addSubMenu(bVar.f25135b, bVar.f25142i, bVar.j, bVar.f25143k);
                        bVar.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z8 = true;
                    }
                }
                z2 = z2;
            } else if (eventType != 3) {
                z2 = z2;
            } else {
                String name3 = xmlPullParser.getName();
                if (z8 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z8 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        bVar.f25135b = 0;
                        bVar.f25136c = 0;
                        bVar.f25137d = 0;
                        bVar.f25138e = 0;
                        bVar.f25139f = true;
                        bVar.f25140g = true;
                    } else if (name3.equals("item")) {
                        if (!bVar.f25141h) {
                            bVar.f25141h = true;
                            bVar.b(bVar.f25134a.add(bVar.f25135b, bVar.f25142i, bVar.j, bVar.f25143k));
                        }
                    } else if (name3.equals("menu")) {
                        z2 = true;
                    }
                    z2 = z2;
                }
            }
            eventType = xmlPullParser.next();
            i4 = 2;
            z2 = z2;
            z8 = z8;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i4, Menu menu) {
        if (!(menu instanceof j)) {
            super.inflate(i4, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z2 = false;
        try {
            try {
                layout = this.f25163c.getResources().getLayout(i4);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof j) {
                    j jVar = (j) menu;
                    if (!jVar.f26172n) {
                        jVar.s();
                        z2 = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z2) {
                    ((j) menu).r();
                }
                layout.close();
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z2) {
                ((j) menu).r();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
