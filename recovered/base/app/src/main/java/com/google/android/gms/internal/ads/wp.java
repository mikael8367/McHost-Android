package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.fatfrog.mchost.R;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wp implements tp {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f14274d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u7.a f14275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cu f14276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dl0 f14277c;

    static {
        String[] strArr = {"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"};
        Integer[] numArr = {1, 2, 3, 4, 5, 6, 7};
        q.e eVar = new q.e(7);
        for (int i4 = 0; i4 < 7; i4++) {
            eVar.put(strArr[i4], numArr[i4]);
        }
        f14274d = Collections.unmodifiableMap(eVar);
    }

    public wp(u7.a aVar, cu cuVar, dl0 dl0Var) {
        this.f14275a = aVar;
        this.f14276b = cuVar;
        this.f14277c = dl0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:188:0x03bf A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0455 A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x045c A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0485 A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x0491 A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x04c6 A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x0539  */
    /* JADX WARN: Code duplicated, block: B:232:0x0541 A[Catch: all -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x054a  */
    /* JADX WARN: Code duplicated, block: B:236:0x0552 A[Catch: all -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x055b  */
    /* JADX WARN: Code duplicated, block: B:240:0x0563 A[Catch: all -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x056a  */
    /* JADX WARN: Code duplicated, block: B:244:0x0572 A[Catch: all -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0579  */
    /* JADX WARN: Code duplicated, block: B:248:0x0581 A[Catch: all -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0588  */
    /* JADX WARN: Code duplicated, block: B:252:0x0590  */
    /* JADX WARN: Code duplicated, block: B:254:0x0596 A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x05e8 A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x065e A[Catch: all -> 0x01ca, TryCatch #0 {all -> 0x01ca, blocks: (B:94:0x01bf, B:96:0x01c3, B:97:0x01c8, B:101:0x01cd, B:103:0x01d5, B:104:0x01da, B:106:0x01dc, B:108:0x01e6, B:109:0x01eb, B:111:0x01ed, B:113:0x01f3, B:114:0x01f8, B:116:0x01fa, B:118:0x0208, B:119:0x021a, B:121:0x0228, B:122:0x023a, B:124:0x0248, B:125:0x025a, B:127:0x0268, B:128:0x027a, B:130:0x0288, B:131:0x0296, B:133:0x02a4, B:134:0x02a6, B:136:0x02aa, B:138:0x02ae, B:140:0x02b4, B:143:0x02bc, B:147:0x02f2, B:153:0x0304, B:217:0x0455, B:218:0x045a, B:220:0x045c, B:222:0x0485, B:224:0x0491, B:226:0x04c9, B:232:0x0541, B:255:0x059c, B:256:0x05b4, B:257:0x05de, B:259:0x05e8, B:260:0x05f3, B:261:0x0619, B:264:0x061c, B:266:0x064a, B:267:0x065c, B:236:0x0552, B:240:0x0563, B:244:0x0572, B:248:0x0581, B:253:0x0592, B:254:0x0596, B:225:0x04c6, B:269:0x065e, B:270:0x0663, B:155:0x0314, B:157:0x0318, B:163:0x0333, B:164:0x033f, B:190:0x03cf, B:192:0x03d3, B:194:0x03d7, B:199:0x03e7, B:200:0x03f6, B:207:0x042c, B:213:0x043c, B:210:0x0432, B:212:0x043a, B:203:0x0423, B:205:0x0429, B:168:0x034c, B:179:0x038d, B:174:0x036b, B:178:0x0386, B:183:0x039a, B:187:0x03aa, B:188:0x03bf, B:214:0x0441, B:215:0x044a, B:272:0x0665, B:273:0x066a, B:275:0x066c, B:276:0x0671), top: B:299:0x01bf, inners: #1 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:159:0x0326. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        int i4;
        int i10;
        char c10;
        int i11;
        char c11;
        int[] iArr;
        int iS;
        int iS2;
        ViewParent parent;
        ViewGroup viewGroup;
        PopupWindow popupWindow;
        RelativeLayout.LayoutParams layoutParams;
        String str;
        dl0 dl0Var;
        char c12;
        int i12;
        int iB;
        int i13;
        int iB2;
        int iB3;
        int i14;
        int i15;
        u00 u00Var = (u00) obj;
        int iIntValue = ((Integer) f14274d.get((String) map.get("a"))).intValue();
        boolean z2 = true;
        if (iIntValue != 5) {
            if (iIntValue != 7) {
                u7.a aVar = this.f14275a;
                if (!aVar.a()) {
                    aVar.b(null);
                    return;
                }
                int i16 = 0;
                if (iIntValue == 1) {
                    cu cuVar = this.f14276b;
                    synchronized (cuVar.I) {
                        try {
                            Activity activity = cuVar.K;
                            if (activity == null) {
                                cuVar.x("Not an activity context. Cannot resize.");
                                return;
                            }
                            u00 u00Var2 = cuVar.J;
                            if (u00Var2.zzN() == null) {
                                cuVar.x("Webview is not yet available, size is not set.");
                                return;
                            }
                            if (u00Var2.zzN().b()) {
                                cuVar.x("Is interstitial. Cannot resize an interstitial.");
                                return;
                            }
                            if (u00Var2.w0()) {
                                cuVar.x("Cannot resize an expanded banner.");
                                return;
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                                z7.d0 d0Var = u7.k.C.f33309c;
                                cuVar.H = z7.d0.n((String) map.get("width"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                                z7.d0 d0Var2 = u7.k.C.f33309c;
                                cuVar.E = z7.d0.n((String) map.get("height"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                                z7.d0 d0Var3 = u7.k.C.f33309c;
                                cuVar.F = z7.d0.n((String) map.get("offsetX"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                                z7.d0 d0Var4 = u7.k.C.f33309c;
                                cuVar.G = z7.d0.n((String) map.get("offsetY"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                                cuVar.f6998f = Boolean.parseBoolean((String) map.get("allowOffscreen"));
                            }
                            String str2 = (String) map.get("customClosePosition");
                            if (!TextUtils.isEmpty(str2)) {
                                cuVar.f6997e = str2;
                            }
                            if (cuVar.H < 0 || cuVar.E < 0) {
                                cuVar.x("Invalid width and height options. Cannot resize.");
                                return;
                            }
                            Window window = activity.getWindow();
                            if (window != null && window.getDecorView() != null) {
                                z7.d0 d0Var5 = u7.k.C.f33309c;
                                int[] iArrP = z7.d0.p(activity);
                                v7.p pVar = v7.p.f34156g;
                                int[] iArr2 = {pVar.f34157a.h(activity, iArrP[0]), pVar.f34157a.h(activity, iArrP[1])};
                                int[] iArrQ = z7.d0.q(activity);
                                int i17 = iArr2[0];
                                int i18 = iArr2[1];
                                int i19 = cuVar.H;
                                if (i19 < 50 || i19 > i17) {
                                    i10 = 50;
                                    c10 = 1;
                                    i11 = 0;
                                    int i20 = z7.z.f37050b;
                                    a8.m.f("Width is too small or too large.");
                                } else {
                                    int i21 = cuVar.E;
                                    if (i21 < 50 || i21 > i18) {
                                        i10 = 50;
                                        c10 = 1;
                                        i11 = 0;
                                        int i22 = z7.z.f37050b;
                                        a8.m.f("Height is too small or too large.");
                                    } else {
                                        if (i21 != i18 || i19 != i17) {
                                            boolean z8 = cuVar.f6998f;
                                            if (z8) {
                                                i10 = 50;
                                                String str3 = cuVar.f6997e;
                                                i11 = 0;
                                                c10 = 1;
                                                switch (str3) {
                                                    case "center":
                                                        iB2 = l.c.b(cuVar.C, cuVar.F, i19 >> 1, -25);
                                                        iB3 = ((cuVar.D + cuVar.G) + (i21 >> 1)) - 25;
                                                        int i23 = iB2;
                                                        i15 = iB3;
                                                        iB = i23;
                                                        break;
                                                    case "top-left":
                                                        iB = cuVar.C + cuVar.F;
                                                        i13 = cuVar.D;
                                                    case "bottom-left":
                                                        iB2 = cuVar.C + cuVar.F;
                                                        i14 = cuVar.D;
                                                        iB3 = l.c.b(i14, cuVar.G, i21, -50);
                                                        int i24 = iB2;
                                                        i15 = iB3;
                                                        iB = i24;
                                                        break;
                                                    case "bottom-right":
                                                        iB2 = l.c.b(cuVar.C, cuVar.F, i19, -50);
                                                        iB3 = l.c.b(cuVar.D, cuVar.G, i21, -50);
                                                        int i25 = iB2;
                                                        i15 = iB3;
                                                        iB = i25;
                                                        break;
                                                    case "bottom-center":
                                                        iB2 = l.c.b(cuVar.C, cuVar.F, i19 >> 1, -25);
                                                        i14 = cuVar.D;
                                                        iB3 = l.c.b(i14, cuVar.G, i21, -50);
                                                        int i26 = iB2;
                                                        i15 = iB3;
                                                        iB = i26;
                                                        break;
                                                    case "top-center":
                                                        iB = l.c.b(cuVar.C, cuVar.F, i19 >> 1, -25);
                                                        i13 = cuVar.D;
                                                    default:
                                                        if (str3.equals("center")) {
                                                            iB2 = l.c.b(cuVar.C, cuVar.F, i19 >> 1, -25);
                                                            iB3 = ((cuVar.D + cuVar.G) + (i21 >> 1)) - 25;
                                                            int i27 = iB2;
                                                            i15 = iB3;
                                                            iB = i27;
                                                            break;
                                                        }
                                                        iB = l.c.b(cuVar.C, cuVar.F, i19, -50);
                                                        i13 = cuVar.D;
                                                        i15 = i13 + cuVar.G;
                                                        break;
                                                }
                                                if (iB >= 0 && iB + 50 <= i17 && i15 >= iArrQ[0]) {
                                                    c12 = c10;
                                                    if (i15 + 50 > iArrQ[1]) {
                                                    }
                                                    if (iArr == null) {
                                                        cuVar.x("Resize location out of screen or close button is not visible.");
                                                        return;
                                                    }
                                                    a8.f fVar = pVar.f34157a;
                                                    iS = a8.f.s(activity.getResources().getDisplayMetrics(), cuVar.H);
                                                    iS2 = a8.f.s(activity.getResources().getDisplayMetrics(), cuVar.E);
                                                    parent = ((View) u00Var2).getParent();
                                                    if (!(parent instanceof ViewGroup)) {
                                                        cuVar.x("Webview is detached, probably in the middle of a resize or expand.");
                                                        return;
                                                    }
                                                    viewGroup = (ViewGroup) parent;
                                                    viewGroup.removeView((View) u00Var2);
                                                    popupWindow = cuVar.P;
                                                    if (popupWindow == null) {
                                                        cuVar.R = viewGroup;
                                                        ((View) u00Var2).setDrawingCacheEnabled(c11);
                                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((View) u00Var2).getDrawingCache());
                                                        ((View) u00Var2).setDrawingCacheEnabled(i11);
                                                        ImageView imageView = new ImageView(activity);
                                                        cuVar.M = imageView;
                                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                                        cuVar.L = u00Var2.zzN();
                                                        cuVar.R.addView(cuVar.M);
                                                    } else {
                                                        popupWindow.dismiss();
                                                    }
                                                    RelativeLayout relativeLayout = new RelativeLayout(activity);
                                                    cuVar.Q = relativeLayout;
                                                    relativeLayout.setBackgroundColor(0);
                                                    cuVar.Q.setLayoutParams(new ViewGroup.LayoutParams(iS, iS2));
                                                    PopupWindow popupWindow2 = new PopupWindow((View) cuVar.Q, iS, iS2, false);
                                                    cuVar.P = popupWindow2;
                                                    popupWindow2.setOutsideTouchable(false);
                                                    cuVar.P.setTouchable(true);
                                                    cuVar.P.setClippingEnabled(!cuVar.f6998f);
                                                    cuVar.Q.addView((View) u00Var2, -1, -1);
                                                    cuVar.N = new LinearLayout(activity);
                                                    int i28 = i10;
                                                    layoutParams = new RelativeLayout.LayoutParams(a8.f.s(activity.getResources().getDisplayMetrics(), i28), a8.f.s(activity.getResources().getDisplayMetrics(), i28));
                                                    str = cuVar.f6997e;
                                                    switch (str.hashCode()) {
                                                        case -1364013995:
                                                            if (!str.equals("center")) {
                                                                layoutParams.addRule(10);
                                                                layoutParams.addRule(11);
                                                            } else {
                                                                layoutParams.addRule(13);
                                                            }
                                                            break;
                                                        case -1012429441:
                                                            if (!str.equals("top-left")) {
                                                                layoutParams.addRule(10);
                                                                layoutParams.addRule(11);
                                                            } else {
                                                                layoutParams.addRule(10);
                                                                layoutParams.addRule(9);
                                                            }
                                                            break;
                                                        case -655373719:
                                                            if (!str.equals("bottom-left")) {
                                                                layoutParams.addRule(10);
                                                                layoutParams.addRule(11);
                                                            } else {
                                                                layoutParams.addRule(12);
                                                                layoutParams.addRule(9);
                                                            }
                                                            break;
                                                        case 1163912186:
                                                            if (!str.equals("bottom-right")) {
                                                                layoutParams.addRule(10);
                                                                layoutParams.addRule(11);
                                                            } else {
                                                                layoutParams.addRule(12);
                                                                layoutParams.addRule(11);
                                                            }
                                                            break;
                                                        case 1288627767:
                                                            if (!str.equals("bottom-center")) {
                                                                layoutParams.addRule(10);
                                                                layoutParams.addRule(11);
                                                            } else {
                                                                layoutParams.addRule(12);
                                                                layoutParams.addRule(14);
                                                            }
                                                            break;
                                                        case 1755462605:
                                                            if (!str.equals("top-center")) {
                                                                layoutParams.addRule(10);
                                                                layoutParams.addRule(11);
                                                            } else {
                                                                layoutParams.addRule(10);
                                                                layoutParams.addRule(14);
                                                            }
                                                            break;
                                                        default:
                                                            layoutParams.addRule(10);
                                                            layoutParams.addRule(11);
                                                            break;
                                                    }
                                                    cuVar.N.setOnClickListener(new au(cuVar));
                                                    cuVar.N.setContentDescription("Close button");
                                                    cuVar.Q.addView(cuVar.N, layoutParams);
                                                    try {
                                                        cuVar.P.showAtLocation(window.getDecorView(), 0, a8.f.s(activity.getResources().getDisplayMetrics(), iArr[0]), a8.f.s(activity.getResources().getDisplayMetrics(), iArr[1]));
                                                        int i29 = iArr[0];
                                                        int i30 = iArr[1];
                                                        dl0Var = cuVar.O;
                                                        if (dl0Var != null) {
                                                            ((xd0) dl0Var.f7314b).f14523c.v1(x70.f14472b);
                                                        }
                                                        cuVar.J.f0(new y0(1, iS, iS2));
                                                        cuVar.y(iArr[0], iArr[1] - z7.d0.q(cuVar.K)[0], cuVar.H, cuVar.E);
                                                        cuVar.z("resized");
                                                        return;
                                                    } catch (RuntimeException e10) {
                                                        String message = e10.getMessage();
                                                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 26);
                                                        sb2.append("Cannot show popup window: ");
                                                        sb2.append(message);
                                                        cuVar.x(sb2.toString());
                                                        RelativeLayout relativeLayout2 = cuVar.Q;
                                                        u00 u00Var3 = cuVar.J;
                                                        relativeLayout2.removeView((View) u00Var3);
                                                        ViewGroup viewGroup2 = cuVar.R;
                                                        if (viewGroup2 != null) {
                                                            viewGroup2.removeView(cuVar.M);
                                                            cuVar.R.addView((View) u00Var3);
                                                            u00Var3.f0(cuVar.L);
                                                        }
                                                        return;
                                                    }
                                                }
                                            } else {
                                                i10 = 50;
                                                c12 = 1;
                                                i11 = 0;
                                            }
                                            if (z8) {
                                                iArr = new int[]{cuVar.C + cuVar.F, cuVar.D + cuVar.G};
                                                c11 = c12;
                                            } else {
                                                int[] iArrP2 = z7.d0.p(activity);
                                                int[] iArr3 = {pVar.f34157a.h(activity, iArrP2[i11]), pVar.f34157a.h(activity, iArrP2[c12])};
                                                int[] iArrQ2 = z7.d0.q(activity);
                                                int i31 = iArr3[i11];
                                                int i32 = cuVar.C + cuVar.F;
                                                int i33 = cuVar.D + cuVar.G;
                                                if (i32 < 0) {
                                                    i12 = i11;
                                                } else {
                                                    int i34 = cuVar.H;
                                                    i12 = i32 + i34 > i31 ? i31 - i34 : i32;
                                                }
                                                int i35 = iArrQ2[i11];
                                                if (i33 < i35) {
                                                    i33 = i35;
                                                } else {
                                                    int i36 = cuVar.E;
                                                    int i37 = i33 + i36;
                                                    int i38 = iArrQ2[c12];
                                                    if (i37 > i38) {
                                                        i33 = i38 - i36;
                                                    }
                                                }
                                                iArr = new int[]{i12, i33};
                                                c11 = c12;
                                            }
                                            if (iArr == null) {
                                                cuVar.x("Resize location out of screen or close button is not visible.");
                                                return;
                                            }
                                            a8.f fVar2 = pVar.f34157a;
                                            iS = a8.f.s(activity.getResources().getDisplayMetrics(), cuVar.H);
                                            iS2 = a8.f.s(activity.getResources().getDisplayMetrics(), cuVar.E);
                                            parent = ((View) u00Var2).getParent();
                                            if (!(parent instanceof ViewGroup)) {
                                                cuVar.x("Webview is detached, probably in the middle of a resize or expand.");
                                                return;
                                            }
                                            viewGroup = (ViewGroup) parent;
                                            viewGroup.removeView((View) u00Var2);
                                            popupWindow = cuVar.P;
                                            if (popupWindow == null) {
                                                cuVar.R = viewGroup;
                                                ((View) u00Var2).setDrawingCacheEnabled(c11);
                                                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((View) u00Var2).getDrawingCache());
                                                ((View) u00Var2).setDrawingCacheEnabled(i11);
                                                ImageView imageView2 = new ImageView(activity);
                                                cuVar.M = imageView2;
                                                imageView2.setImageBitmap(bitmapCreateBitmap2);
                                                cuVar.L = u00Var2.zzN();
                                                cuVar.R.addView(cuVar.M);
                                            } else {
                                                popupWindow.dismiss();
                                            }
                                            RelativeLayout relativeLayout3 = new RelativeLayout(activity);
                                            cuVar.Q = relativeLayout3;
                                            relativeLayout3.setBackgroundColor(0);
                                            cuVar.Q.setLayoutParams(new ViewGroup.LayoutParams(iS, iS2));
                                            PopupWindow popupWindow3 = new PopupWindow((View) cuVar.Q, iS, iS2, false);
                                            cuVar.P = popupWindow3;
                                            popupWindow3.setOutsideTouchable(false);
                                            cuVar.P.setTouchable(true);
                                            cuVar.P.setClippingEnabled(!cuVar.f6998f);
                                            cuVar.Q.addView((View) u00Var2, -1, -1);
                                            cuVar.N = new LinearLayout(activity);
                                            int i210 = i10;
                                            layoutParams = new RelativeLayout.LayoutParams(a8.f.s(activity.getResources().getDisplayMetrics(), i210), a8.f.s(activity.getResources().getDisplayMetrics(), i210));
                                            str = cuVar.f6997e;
                                            switch (str.hashCode()) {
                                                case -1364013995:
                                                    if (!str.equals("center")) {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(11);
                                                    } else {
                                                        layoutParams.addRule(13);
                                                    }
                                                    break;
                                                case -1012429441:
                                                    if (!str.equals("top-left")) {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(11);
                                                    } else {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(9);
                                                    }
                                                    break;
                                                case -655373719:
                                                    if (!str.equals("bottom-left")) {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(11);
                                                    } else {
                                                        layoutParams.addRule(12);
                                                        layoutParams.addRule(9);
                                                    }
                                                    break;
                                                case 1163912186:
                                                    if (!str.equals("bottom-right")) {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(11);
                                                    } else {
                                                        layoutParams.addRule(12);
                                                        layoutParams.addRule(11);
                                                    }
                                                    break;
                                                case 1288627767:
                                                    if (!str.equals("bottom-center")) {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(11);
                                                    } else {
                                                        layoutParams.addRule(12);
                                                        layoutParams.addRule(14);
                                                    }
                                                    break;
                                                case 1755462605:
                                                    if (!str.equals("top-center")) {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(11);
                                                    } else {
                                                        layoutParams.addRule(10);
                                                        layoutParams.addRule(14);
                                                    }
                                                    break;
                                                default:
                                                    layoutParams.addRule(10);
                                                    layoutParams.addRule(11);
                                                    break;
                                            }
                                            cuVar.N.setOnClickListener(new au(cuVar));
                                            cuVar.N.setContentDescription("Close button");
                                            cuVar.Q.addView(cuVar.N, layoutParams);
                                            cuVar.P.showAtLocation(window.getDecorView(), 0, a8.f.s(activity.getResources().getDisplayMetrics(), iArr[0]), a8.f.s(activity.getResources().getDisplayMetrics(), iArr[1]));
                                            int i211 = iArr[0];
                                            int i39 = iArr[1];
                                            dl0Var = cuVar.O;
                                            if (dl0Var != null) {
                                                ((xd0) dl0Var.f7314b).f14523c.v1(x70.f14472b);
                                            }
                                            cuVar.J.f0(new y0(1, iS, iS2));
                                            cuVar.y(iArr[0], iArr[1] - z7.d0.q(cuVar.K)[0], cuVar.H, cuVar.E);
                                            cuVar.z("resized");
                                            return;
                                        }
                                        int i40 = z7.z.f37050b;
                                        a8.m.f("Cannot resize to a full-screen ad.");
                                        i10 = 50;
                                        c10 = 1;
                                        i11 = 0;
                                    }
                                }
                                iArr = null;
                                c11 = c10;
                                if (iArr == null) {
                                    cuVar.x("Resize location out of screen or close button is not visible.");
                                    return;
                                }
                                a8.f fVar3 = pVar.f34157a;
                                iS = a8.f.s(activity.getResources().getDisplayMetrics(), cuVar.H);
                                iS2 = a8.f.s(activity.getResources().getDisplayMetrics(), cuVar.E);
                                parent = ((View) u00Var2).getParent();
                                if (!(parent instanceof ViewGroup)) {
                                    cuVar.x("Webview is detached, probably in the middle of a resize or expand.");
                                    return;
                                }
                                viewGroup = (ViewGroup) parent;
                                viewGroup.removeView((View) u00Var2);
                                popupWindow = cuVar.P;
                                if (popupWindow == null) {
                                    cuVar.R = viewGroup;
                                    ((View) u00Var2).setDrawingCacheEnabled(c11);
                                    Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(((View) u00Var2).getDrawingCache());
                                    ((View) u00Var2).setDrawingCacheEnabled(i11);
                                    ImageView imageView3 = new ImageView(activity);
                                    cuVar.M = imageView3;
                                    imageView3.setImageBitmap(bitmapCreateBitmap3);
                                    cuVar.L = u00Var2.zzN();
                                    cuVar.R.addView(cuVar.M);
                                } else {
                                    popupWindow.dismiss();
                                }
                                RelativeLayout relativeLayout4 = new RelativeLayout(activity);
                                cuVar.Q = relativeLayout4;
                                relativeLayout4.setBackgroundColor(0);
                                cuVar.Q.setLayoutParams(new ViewGroup.LayoutParams(iS, iS2));
                                PopupWindow popupWindow4 = new PopupWindow((View) cuVar.Q, iS, iS2, false);
                                cuVar.P = popupWindow4;
                                popupWindow4.setOutsideTouchable(false);
                                cuVar.P.setTouchable(true);
                                cuVar.P.setClippingEnabled(!cuVar.f6998f);
                                cuVar.Q.addView((View) u00Var2, -1, -1);
                                cuVar.N = new LinearLayout(activity);
                                int i212 = i10;
                                layoutParams = new RelativeLayout.LayoutParams(a8.f.s(activity.getResources().getDisplayMetrics(), i212), a8.f.s(activity.getResources().getDisplayMetrics(), i212));
                                str = cuVar.f6997e;
                                switch (str.hashCode()) {
                                    case -1364013995:
                                        if (!str.equals("center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(13);
                                        }
                                        break;
                                    case -1012429441:
                                        if (!str.equals("top-left")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(9);
                                        }
                                        break;
                                    case -655373719:
                                        if (!str.equals("bottom-left")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(9);
                                        }
                                        break;
                                    case 1163912186:
                                        if (!str.equals("bottom-right")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(11);
                                        }
                                        break;
                                    case 1288627767:
                                        if (!str.equals("bottom-center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(14);
                                        }
                                        break;
                                    case 1755462605:
                                        if (!str.equals("top-center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(14);
                                        }
                                        break;
                                    default:
                                        layoutParams.addRule(10);
                                        layoutParams.addRule(11);
                                        break;
                                }
                                cuVar.N.setOnClickListener(new au(cuVar));
                                cuVar.N.setContentDescription("Close button");
                                cuVar.Q.addView(cuVar.N, layoutParams);
                                cuVar.P.showAtLocation(window.getDecorView(), 0, a8.f.s(activity.getResources().getDisplayMetrics(), iArr[0]), a8.f.s(activity.getResources().getDisplayMetrics(), iArr[1]));
                                int i213 = iArr[0];
                                int i310 = iArr[1];
                                dl0Var = cuVar.O;
                                if (dl0Var != null) {
                                    ((xd0) dl0Var.f7314b).f14523c.v1(x70.f14472b);
                                }
                                cuVar.J.f0(new y0(1, iS, iS2));
                                cuVar.y(iArr[0], iArr[1] - z7.d0.q(cuVar.K)[0], cuVar.H, cuVar.E);
                                cuVar.z("resized");
                                return;
                            }
                            cuVar.x("Activity context is not ready, cannot get window or decor view.");
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                if (iIntValue == 3) {
                    eu euVar = new eu(u00Var, map);
                    Activity activity2 = euVar.f7719e;
                    if (activity2 == null) {
                        euVar.x("Activity context is not available");
                        return;
                    }
                    u7.k kVar = u7.k.C;
                    z7.d0 d0Var6 = kVar.f33309c;
                    if (!((Boolean) we.c.q(activity2, ql.f12078b)).booleanValue() || d9.b.a(activity2).f1976a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        euVar.x("Feature is not supported by the device.");
                        return;
                    }
                    String str4 = (String) map.get("iurl");
                    if (TextUtils.isEmpty(str4)) {
                        euVar.x("Image url cannot be empty.");
                        return;
                    }
                    if (!URLUtil.isValidUrl(str4)) {
                        euVar.x("Invalid image url: ".concat(String.valueOf(str4)));
                        return;
                    }
                    String lastPathSegment = Uri.parse(str4).getLastPathSegment();
                    if (TextUtils.isEmpty(lastPathSegment) || !lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
                        euVar.x("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
                        return;
                    }
                    Resources resourcesC = kVar.f33314h.c();
                    AlertDialog.Builder builderK = z7.d0.k(activity2);
                    builderK.setTitle(resourcesC != null ? resourcesC.getString(R.string.s1) : "Save image");
                    builderK.setMessage(resourcesC != null ? resourcesC.getString(R.string.s2) : "Allow Ad to store image in Picture gallery?");
                    builderK.setPositiveButton(resourcesC != null ? resourcesC.getString(R.string.s3) : "Accept", new ni0(euVar, str4, lastPathSegment));
                    builderK.setNegativeButton(resourcesC != null ? resourcesC.getString(R.string.s4) : "Decline", new du(euVar, i16));
                    builderK.create().show();
                    return;
                }
                if (iIntValue == 4) {
                    zt ztVar = new zt(u00Var, map);
                    Activity activity3 = ztVar.f15773f;
                    if (activity3 == null) {
                        ztVar.x("Activity context is not available.");
                        return;
                    }
                    u7.k kVar2 = u7.k.C;
                    z7.d0 d0Var7 = kVar2.f33309c;
                    Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event");
                    w8.z.i(type, "Intent can not be null");
                    if (activity3.getPackageManager().queryIntentActivities(type, 0).isEmpty()) {
                        ztVar.x("This feature is not available on the device.");
                        return;
                    }
                    AlertDialog.Builder builderK2 = z7.d0.k(activity3);
                    Resources resourcesC2 = kVar2.f33314h.c();
                    builderK2.setTitle(resourcesC2 != null ? resourcesC2.getString(R.string.s5) : "Create calendar event");
                    builderK2.setMessage(resourcesC2 != null ? resourcesC2.getString(R.string.s6) : "Allow Ad to create a calendar event?");
                    builderK2.setPositiveButton(resourcesC2 != null ? resourcesC2.getString(R.string.s3) : "Accept", new yt(ztVar, i16));
                    builderK2.setNegativeButton(resourcesC2 != null ? resourcesC2.getString(R.string.s4) : "Decline", new yt(ztVar, z2 ? 1 : 0));
                    builderK2.create().show();
                    return;
                }
                if (iIntValue != 5) {
                    if (iIntValue == 6) {
                        this.f14276b.B(true);
                        return;
                    } else if (iIntValue != 7) {
                        int i41 = z7.z.f37050b;
                        a8.m.e("Unknown MRAID command called.");
                        return;
                    }
                }
            }
            ((xd0) this.f14277c.f7314b).f14532m.c();
            return;
        }
        String str5 = (String) map.get("forceOrientation");
        boolean z10 = map.containsKey("allowOrientationChange") ? Boolean.parseBoolean((String) map.get("allowOrientationChange")) : true;
        if (u00Var == null) {
            int i42 = z7.z.f37050b;
            a8.m.f("AdWebView is null");
            return;
        }
        if ("portrait".equalsIgnoreCase(str5)) {
            i4 = 7;
        } else if ("landscape".equalsIgnoreCase(str5)) {
            i4 = 6;
        } else {
            i4 = z10 ? -1 : 14;
        }
        u00Var.R(i4);
    }
}
