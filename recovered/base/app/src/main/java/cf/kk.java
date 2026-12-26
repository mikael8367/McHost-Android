package cf;

import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.system.Os;
import android.util.Log;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.util.NativeProcess;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class kk extends cg.i implements kg.e {
    public int C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4174a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4179f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public kk(ag.c cVar, kg.a aVar, kg.f fVar, xg.h hVar, xg.g[] gVarArr) {
        super(2, cVar);
        this.F = gVarArr;
        this.f4177d = aVar;
        this.G = (cg.i) fVar;
        this.f4176c = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x028e A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02a6 A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x032e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0340 A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0372 A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x03b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x03d9 A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x040c A[Catch: Exception -> 0x041a, TryCatch #4 {Exception -> 0x041a, blocks: (B:143:0x03f5, B:145:0x040c, B:147:0x0411), top: B:239:0x03f5 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0411 A[Catch: Exception -> 0x041a, TRY_LEAVE, TryCatch #4 {Exception -> 0x041a, blocks: (B:143:0x03f5, B:145:0x040c, B:147:0x0411), top: B:239:0x03f5 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0433  */
    /* JADX WARN: Code duplicated, block: B:152:0x0436  */
    /* JADX WARN: Code duplicated, block: B:154:0x043a A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0481 A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0493  */
    /* JADX WARN: Code duplicated, block: B:169:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:172:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:173:0x04da A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x050f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0523 A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x052d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0530  */
    /* JADX WARN: Code duplicated, block: B:198:0x066b A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x067b A[Catch: all -> 0x06c2, TRY_LEAVE, TryCatch #2 {all -> 0x06c2, blocks: (B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb), top: B:238:0x0675, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0681 A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, DONT_GENERATE, TRY_ENTER, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x06ba A[Catch: all -> 0x06c2, TRY_ENTER, TryCatch #2 {all -> 0x06c2, blocks: (B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb), top: B:238:0x0675, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x06c4 A[Catch: all -> 0x06c2, TryCatch #2 {all -> 0x06c2, blocks: (B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb), top: B:238:0x0675, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0754  */
    /* JADX WARN: Code duplicated, block: B:234:0x077c  */
    /* JADX WARN: Code duplicated, block: B:236:0x0549 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0675 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x05fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:95:0x026a A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0280  */
    /* JADX WARN: Code duplicated, block: B:98:0x0282 A[Catch: Exception -> 0x0040, CancellationException -> 0x0043, PHI: r0 r1 r2 r3 r16
      0x0282: PHI (r0v67 int) = (r0v65 int), (r0v65 int), (r0v211 int) binds: [B:94:0x0268, B:96:0x027e, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0282: PHI (r1v45 int) = (r1v43 int), (r1v43 int), (r1v62 int) binds: [B:94:0x0268, B:96:0x027e, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0282: PHI (r2v28 cf.w) = (r2v26 cf.w), (r2v26 cf.w), (r2v37 cf.w) binds: [B:94:0x0268, B:96:0x027e, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0282: PHI (r3v18 java.lang.String) = (r3v16 java.lang.String), (r3v16 java.lang.String), (r3v43 java.lang.String) binds: [B:94:0x0268, B:96:0x027e, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0282: PHI (r16v5 int) = (r16v3 int), (r16v3 int), (r16v9 int) binds: [B:94:0x0268, B:96:0x027e, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE], TryCatch #11 {CancellationException -> 0x0043, Exception -> 0x0040, blocks: (B:8:0x0032, B:170:0x04cd, B:174:0x04fe, B:180:0x0519, B:182:0x0523, B:188:0x0532, B:189:0x0548, B:191:0x05a5, B:192:0x05a6, B:193:0x05fd, B:195:0x0603, B:196:0x0604, B:198:0x066b, B:199:0x066e, B:200:0x0674, B:205:0x0681, B:206:0x0682, B:214:0x06cc, B:215:0x06cd, B:217:0x06cf, B:218:0x06d0, B:220:0x06d2, B:221:0x06d3, B:222:0x06d4, B:173:0x04da, B:17:0x005a, B:98:0x0282, B:100:0x028e, B:103:0x0296, B:105:0x02a6, B:107:0x02b4, B:109:0x02c9, B:119:0x0304, B:121:0x030a, B:122:0x031b, B:124:0x0325, B:129:0x0330, B:131:0x0340, B:133:0x0372, B:136:0x03b2, B:137:0x03c8, B:139:0x03d9, B:142:0x03e1, B:149:0x041a, B:154:0x043a, B:156:0x0481, B:158:0x0487, B:163:0x0496, B:224:0x06d7, B:126:0x032b, B:118:0x0300, B:226:0x06da, B:20:0x006d, B:85:0x0207, B:87:0x0217, B:89:0x0225, B:91:0x0244, B:92:0x024c, B:95:0x026a, B:23:0x0077, B:25:0x0090, B:26:0x009b, B:42:0x00dc, B:44:0x00e2, B:46:0x00e6, B:48:0x0114, B:53:0x011e, B:57:0x012a, B:60:0x0147, B:62:0x014d, B:67:0x0160, B:74:0x0171, B:71:0x0169, B:77:0x01a7, B:79:0x01b2, B:81:0x01c6, B:78:0x01aa, B:32:0x00ba, B:37:0x00d1, B:40:0x00d8, B:36:0x00cd, B:190:0x0549, B:201:0x0675, B:203:0x067b, B:208:0x06ba, B:209:0x06c1, B:212:0x06c4, B:213:0x06cb, B:33:0x00be, B:194:0x05fe), top: B:249:0x0014, inners: #1, #2, #7, #10 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:154:0x043a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:173:0x04da, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final Object j(Object obj) {
        Object objI;
        ni niVar;
        int i4;
        String str;
        w wVar;
        int i10;
        int i11;
        String strConcat;
        ServerProcess serverProcess;
        int i12;
        int i13;
        int i14;
        ServerProcess serverProcess2;
        String str2;
        File fileI0;
        List listE;
        List list;
        String str3;
        int i15;
        w wVar2;
        String str4;
        File file;
        ServerProcess serverProcess3;
        xe.g gVar;
        long j;
        w wVar3;
        String str5;
        Object objB;
        ServerProcess serverProcess4;
        File file2;
        String str6;
        w wVar4;
        String str7;
        File[] fileArrListFiles;
        int length;
        int i16;
        Object objI2;
        boolean z2;
        int[] iArrK;
        int i17;
        bi.c cVar;
        ServerProcess serverProcess5;
        ServerProcess serverProcess6;
        ug.i1 i1Var;
        ServerProcess serverProcess7;
        FileOutputStream fileOutputStream;
        List list2;
        String str8;
        kk kkVar = this;
        ug.c0 c0Var = (ug.c0) kkVar.D;
        hj.i();
        bg.a aVar = bg.a.f2840a;
        int i18 = kkVar.C;
        int i19 = 3;
        char c10 = 1;
        try {
            if (i18 != 0) {
                if (i18 == 1) {
                    i11 = kkVar.f4179f;
                    i10 = kkVar.f4178e;
                    wVar = (w) kkVar.f4175b;
                    str = (String) kkVar.f4177d;
                    n5.y(obj);
                    i4 = 0;
                } else {
                    if (i18 == 2) {
                        i11 = kkVar.f4179f;
                        i10 = kkVar.f4178e;
                        wVar = (w) kkVar.f4175b;
                        str = (String) kkVar.f4177d;
                        n5.y(obj);
                        i4 = 0;
                        i12 = i10;
                        i13 = i11;
                        if (!((ServerProcess) kkVar.f4176c).C && ug.e0.z(c0Var)) {
                            if (((ServerProcess) kkVar.f4176c).k0().k() == xe.k.f35995a || ((ServerProcess) kkVar.f4176c).k0().g() != null || new File(((ServerProcess) kkVar.f4176c).l0(), "versions").isDirectory()) {
                                i14 = 2;
                            } else {
                                ((ServerProcess) kkVar.f4176c).f18735d0.j("Downloading Paper setup files...");
                                ServerProcess serverProcess8 = (ServerProcess) kkVar.f4176c;
                                try {
                                    sg.i iVar = f.f3643a;
                                    File filesDir = serverProcess8.f18732c.getFilesDir();
                                    kotlin.jvm.internal.m.e(filesDir, "getFilesDir(...)");
                                    i14 = 2;
                                    try {
                                        f.i(filesDir, serverProcess8.l0(), new androidx.room.i0(serverProcess8), new com.unity3d.services.core.di.k(i19));
                                        objI2 = vf.r.f34459a;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        objI2 = n5.i(th);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i14 = 2;
                                }
                                Throwable thB = vf.i.b(objI2);
                                if (thB != null) {
                                    Log.w("McHostPaper", "Vanilla jar download left to Paperclip: " + thB);
                                }
                                if (((ServerProcess) kkVar.f4176c).C || !ug.e0.z(c0Var)) {
                                    return vf.r.f34459a;
                                }
                            }
                            serverProcess2 = (ServerProcess) kkVar.f4176c;
                            if (!qf.t.c(serverProcess2.f18732c, serverProcess2.l0())) {
                                ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35980a);
                                ((ServerProcess) kkVar.f4176c).f18731b0.j(new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                                ((ServerProcess) kkVar.f4176c).f18735d0.j("Minecraft EULA required");
                                ((ServerProcess) kkVar.f4176c).s0("Minecraft EULA must be accepted by the user before this server can start.", xe.a.f35934c);
                                return vf.r.f34459a;
                            }
                            j5.A(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                            ServerProcess.Z((ServerProcess) kkVar.f4176c);
                            j5.G(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                            ServerProcess.Y((ServerProcess) kkVar.f4176c);
                            if (((ServerProcess) kkVar.f4176c).k0().g() == null && i12 == 0) {
                                File fileL0 = ((ServerProcess) kkVar.f4176c).l0();
                                ((ServerProcess) kkVar.f4176c).k0().getClass();
                                af.x2.b(fileL0);
                            }
                            ServerProcess.C((ServerProcess) kkVar.f4176c);
                            if (!((ServerProcess) kkVar.f4176c).C && ug.e0.z(c0Var)) {
                                str2 = ((ServerProcess) kkVar.f4176c).f18732c.getApplicationInfo().nativeLibraryDir;
                                fileI0 = ((ServerProcess) kkVar.f4176c).i0(wVar);
                                try {
                                    new File(fileI0, "lib/modules").setReadable(true, true);
                                    fileArrListFiles = new File(fileI0, "lib").listFiles();
                                    if (fileArrListFiles != null) {
                                        length = fileArrListFiles.length;
                                        for (i16 = i4; i16 < length; i16++) {
                                            fileArrListFiles[i16].setReadable(true, true);
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                ServerProcess.c((ServerProcess) kkVar.f4176c, str);
                                listE = df.q.e(((ServerProcess) kkVar.f4176c).l0());
                                if (listE.isEmpty()) {
                                    list = null;
                                } else {
                                    list = listE;
                                }
                                if (list != null) {
                                    serverProcess3 = (ServerProcess) kkVar.f4176c;
                                    serverProcess3.u0("A server process from an earlier run of McHost is still working in this server's folder (" + wf.m.s0(list, null, null, null, null, 63) + "). Asking it to save and stop first...");
                                    androidx.room.h hVar = new androidx.room.h(serverProcess3, 26);
                                    bf.b bVar = new bf.b(c0Var);
                                    androidx.room.h hVar2 = new androidx.room.h(serverProcess3, 27);
                                    gVar = serverProcess3.f18728a;
                                    if (gVar.E == null || (gVar.f35958e == xe.k.f35995a && c1.g(gVar.f35973u))) {
                                        j = 90000;
                                    } else {
                                        j = DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS;
                                    }
                                    af.d0 d0Var = new af.d0(serverProcess3, 3);
                                    kkVar.D = c0Var;
                                    kkVar.f4177d = str;
                                    kkVar.f4175b = wVar;
                                    kkVar.G = str2;
                                    kkVar.E = fileI0;
                                    kkVar.F = serverProcess3;
                                    kkVar.f4178e = i12;
                                    kkVar.f4179f = i13;
                                    kkVar.C = 3;
                                    long j10 = j;
                                    wVar3 = wVar;
                                    str5 = str;
                                    try {
                                        objB = df.q.b(list, hVar, bVar, hVar2, j10, d0Var, kkVar);
                                        kkVar = kkVar;
                                        if (objB != aVar) {
                                            serverProcess4 = serverProcess3;
                                            file2 = fileI0;
                                            str6 = str2;
                                            wVar4 = wVar3;
                                            str7 = str5;
                                        }
                                        return aVar;
                                    } catch (CancellationException e10) {
                                        e = e10;
                                        kkVar = kkVar;
                                        if (((ServerProcess) kkVar.f4176c).C) {
                                            throw e;
                                        }
                                        ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35980a);
                                        ((ServerProcess) kkVar.f4176c).f18731b0.j(new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                                        ((ServerProcess) kkVar.f4176c).f18735d0.j("Stopped");
                                    } catch (Exception e11) {
                                        e = e11;
                                        kkVar = kkVar;
                                        ze.i iVar2 = ze.i.f37320a;
                                        xe.g gVarK0 = ((ServerProcess) kkVar.f4176c).k0();
                                        String str9 = e.getClass().getSimpleName() + ": " + e.getMessage();
                                        String str10 = ((ServerProcess) kkVar.f4176c).f18747l;
                                        ze.m mVar = ze.m.f37368a;
                                        ze.i.a(gVarK0, "START_JVM", "INSTALL_FAILED", str9, str10, 0, ze.m.b(e), 0, null, null, null, 1952);
                                        ((ServerProcess) kkVar.f4176c).s0("Boot error: " + e.getMessage(), xe.a.f35935d);
                                        ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35983d);
                                    }
                                } else {
                                    c10 = 1;
                                    str3 = str2;
                                    i15 = i12;
                                    wVar2 = wVar;
                                    str4 = str;
                                    file = fileI0;
                                }
                                if (!((ServerProcess) kkVar.f4176c).C && ug.e0.z(c0Var)) {
                                    if (i15 != 0) {
                                        z2 = c10;
                                    } else {
                                        z2 = i4;
                                    }
                                    iArrK = k(z2, str3, (ServerProcess) kkVar.f4176c, str4, wVar2, file);
                                    i17 = iArrK[i4];
                                    cVar = new bi.c(i17);
                                    serverProcess5 = (ServerProcess) kkVar.f4176c;
                                    synchronized (serverProcess5.f18755p) {
                                        serverProcess5.f18757q = cVar;
                                        serverProcess5.f18753o = i17;
                                        serverProcess5.f18765u = ParcelFileDescriptor.adoptFd(iArrK[c10]);
                                        serverProcess5.f18767v = ParcelFileDescriptor.adoptFd(iArrK[i14]);
                                        serverProcess5.f18769w = ParcelFileDescriptor.adoptFd(iArrK[3]);
                                        ParcelFileDescriptor parcelFileDescriptor = serverProcess5.f18765u;
                                        kotlin.jvm.internal.m.c(parcelFileDescriptor);
                                        serverProcess5.f18759r = new FileOutputStream(parcelFileDescriptor.getFileDescriptor());
                                        ParcelFileDescriptor parcelFileDescriptor2 = serverProcess5.f18767v;
                                        kotlin.jvm.internal.m.c(parcelFileDescriptor2);
                                        serverProcess5.f18761s = new FileInputStream(parcelFileDescriptor2.getFileDescriptor());
                                        ParcelFileDescriptor parcelFileDescriptor3 = serverProcess5.f18769w;
                                        kotlin.jvm.internal.m.c(parcelFileDescriptor3);
                                        serverProcess5.f18763t = new FileInputStream(parcelFileDescriptor3.getFileDescriptor());
                                    }
                                    ((ServerProcess) kkVar.f4176c).f18772x0 = SystemClock.elapsedRealtime();
                                    ((ServerProcess) kkVar.f4176c).f18749m = wVar2.f5133a;
                                    ze.i iVar3 = ze.i.f37320a;
                                    xe.g gVarK1 = ((ServerProcess) kkVar.f4176c).k0();
                                    ServerProcess serverProcess9 = (ServerProcess) kkVar.f4176c;
                                    iVar3.c(gVarK1, serverProcess9.f18747l, c10, serverProcess9.f18749m);
                                    ((ServerProcess) kkVar.f4176c).f18774y0 = 0L;
                                    ((ServerProcess) kkVar.f4176c).f18758q0 = null;
                                    ((ServerProcess) kkVar.f4176c).f18760r0.m();
                                    ((ServerProcess) kkVar.f4176c).f18762s0.c();
                                    serverProcess6 = (ServerProcess) kkVar.f4176c;
                                    synchronized (serverProcess6.f18746k0) {
                                        serverProcess6.f18746k0.clear();
                                    }
                                    ((ServerProcess) kkVar.f4176c).X.j(new xe.j());
                                    ((ServerProcess) kkVar.f4176c).u0("Native process fork-exec complete (PID=" + i17 + ").");
                                    ((ServerProcess) kkVar.f4176c).u0("Opening STDIN/STDOUT/STDERR pipes...");
                                    ag.c cVar2 = null;
                                    ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar2, 1), i14);
                                    ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar2, i4), 2);
                                    i1Var = ((ServerProcess) kkVar.f4176c).K;
                                    if (i1Var != null) {
                                        i1Var.cancel(null);
                                    }
                                    serverProcess7 = (ServerProcess) kkVar.f4176c;
                                    synchronized (serverProcess7.f18755p) {
                                        try {
                                            if (serverProcess7.f18757q == cVar) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            fileOutputStream = serverProcess7.f18759r;
                                            if (fileOutputStream != null) {
                                                throw new IllegalArgumentException("Required value was null.");
                                            }
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                    ((ServerProcess) kkVar.f4176c).K = ug.e0.D(c0Var, ug.p0.a(), null, new af.n(fileOutputStream, (ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                    ug.e0.D(c0Var, ug.p0.a(), null, new bf.a2((ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                    return vf.r.f34459a;
                                }
                                return vf.r.f34459a;
                            }
                            return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                    if (i18 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i20 = kkVar.f4178e;
                    serverProcess4 = (ServerProcess) kkVar.F;
                    file2 = (File) kkVar.E;
                    str6 = (String) kkVar.G;
                    wVar4 = (w) kkVar.f4175b;
                    str7 = (String) kkVar.f4177d;
                    n5.y(obj);
                    i12 = i20;
                    i14 = 2;
                    i4 = 0;
                    objB = obj;
                }
                list2 = (List) objB;
                if (list2.isEmpty()) {
                    str8 = "The earlier server process has ended.";
                } else {
                    str8 = "The earlier server process could not be ended (" + wf.m.s0(list2, null, null, null, null, 63) + "); the start may fail because the world is still in use.";
                }
                serverProcess4.u0(str8);
                file = file2;
                str3 = str6;
                str4 = str7;
                i15 = i12;
                wVar2 = wVar4;
                if (!((ServerProcess) kkVar.f4176c).C) {
                    if (i15 != 0) {
                        z2 = c10;
                    } else {
                        z2 = i4;
                    }
                    iArrK = k(z2, str3, (ServerProcess) kkVar.f4176c, str4, wVar2, file);
                    i17 = iArrK[i4];
                    cVar = new bi.c(i17);
                    serverProcess5 = (ServerProcess) kkVar.f4176c;
                    synchronized (serverProcess5.f18755p) {
                        serverProcess5.f18757q = cVar;
                        serverProcess5.f18753o = i17;
                        serverProcess5.f18765u = ParcelFileDescriptor.adoptFd(iArrK[c10]);
                        serverProcess5.f18767v = ParcelFileDescriptor.adoptFd(iArrK[i14]);
                        serverProcess5.f18769w = ParcelFileDescriptor.adoptFd(iArrK[3]);
                        ParcelFileDescriptor parcelFileDescriptor4 = serverProcess5.f18765u;
                        kotlin.jvm.internal.m.c(parcelFileDescriptor4);
                        serverProcess5.f18759r = new FileOutputStream(parcelFileDescriptor4.getFileDescriptor());
                        ParcelFileDescriptor parcelFileDescriptor5 = serverProcess5.f18767v;
                        kotlin.jvm.internal.m.c(parcelFileDescriptor5);
                        serverProcess5.f18761s = new FileInputStream(parcelFileDescriptor5.getFileDescriptor());
                        ParcelFileDescriptor parcelFileDescriptor6 = serverProcess5.f18769w;
                        kotlin.jvm.internal.m.c(parcelFileDescriptor6);
                        serverProcess5.f18763t = new FileInputStream(parcelFileDescriptor6.getFileDescriptor());
                        ((ServerProcess) kkVar.f4176c).f18772x0 = SystemClock.elapsedRealtime();
                        ((ServerProcess) kkVar.f4176c).f18749m = wVar2.f5133a;
                        ze.i iVar4 = ze.i.f37320a;
                        xe.g gVarK2 = ((ServerProcess) kkVar.f4176c).k0();
                        ServerProcess serverProcess10 = (ServerProcess) kkVar.f4176c;
                        iVar4.c(gVarK2, serverProcess10.f18747l, c10, serverProcess10.f18749m);
                        ((ServerProcess) kkVar.f4176c).f18774y0 = 0L;
                        ((ServerProcess) kkVar.f4176c).f18758q0 = null;
                        ((ServerProcess) kkVar.f4176c).f18760r0.m();
                        ((ServerProcess) kkVar.f4176c).f18762s0.c();
                        serverProcess6 = (ServerProcess) kkVar.f4176c;
                        synchronized (serverProcess6.f18746k0) {
                            serverProcess6.f18746k0.clear();
                            ((ServerProcess) kkVar.f4176c).X.j(new xe.j());
                            ((ServerProcess) kkVar.f4176c).u0("Native process fork-exec complete (PID=" + i17 + ").");
                            ((ServerProcess) kkVar.f4176c).u0("Opening STDIN/STDOUT/STDERR pipes...");
                            ag.c cVar3 = null;
                            ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar3, 1), i14);
                            ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar3, i4), 2);
                            i1Var = ((ServerProcess) kkVar.f4176c).K;
                            if (i1Var != null) {
                                i1Var.cancel(null);
                            }
                            serverProcess7 = (ServerProcess) kkVar.f4176c;
                            synchronized (serverProcess7.f18755p) {
                                if (serverProcess7.f18757q == cVar) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                fileOutputStream = serverProcess7.f18759r;
                                if (fileOutputStream != null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                ((ServerProcess) kkVar.f4176c).K = ug.e0.D(c0Var, ug.p0.a(), null, new af.n(fileOutputStream, (ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                ug.e0.D(c0Var, ug.p0.a(), null, new bf.a2((ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                return vf.r.f34459a;
                            }
                        }
                    }
                }
                return vf.r.f34459a;
            }
            n5.y(obj);
            ((ServerProcess) kkVar.f4176c).F = System.currentTimeMillis();
            if (!((ServerProcess) kkVar.f4176c).l0().exists()) {
                ((ServerProcess) kkVar.f4176c).l0().mkdirs();
            }
            String strM = ServerProcess.m((ServerProcess) kkVar.f4176c);
            int i21 = ((ServerProcess) kkVar.f4176c).k0().k() == xe.k.f36000f ? 1 : 0;
            if (i21 != 0) {
                niVar = null;
            } else {
                try {
                    objI = new p4().e(((ServerProcess) kkVar.f4176c).l0(), strM);
                } catch (Throwable th5) {
                    objI = n5.i(th5);
                }
                if (vf.i.c(objI)) {
                    objI = null;
                }
                niVar = (ni) objI;
            }
            if ((niVar != null ? niVar.e() : null) == lj.MOHIST) {
                ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35983d);
                ((ServerProcess) kkVar.f4176c).f18731b0.j(new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                ((ServerProcess) kkVar.f4176c).f18735d0.j("Mohist not supported");
                ServerProcess serverProcess11 = (ServerProcess) kkVar.f4176c;
                String strC = niVar.c();
                if (strC == null) {
                    strConcat = null;
                } else {
                    if (sg.k.s0(strC)) {
                        strC = null;
                    }
                    if (strC != null) {
                        strConcat = " ".concat(strC);
                    } else {
                        strConcat = null;
                    }
                }
                if (strConcat == null) {
                    strConcat = "";
                }
                serverProcess11.s0("Mohist" + strConcat + " detected, but it is not currently supported on Android in McHost. Mohist uses Java instrumentation, and the bundled Android Java runtime crashes in libinstrument.so before the server reaches RUNNING. Use a prepared Forge, Fabric, or Arclight server pack instead.", xe.a.f35935d);
                return vf.r.f34459a;
            }
            int i22 = (niVar != null && niVar.b() && ((ServerProcess) kkVar.f4176c).k0().b()) ? 1 : 0;
            if ((niVar == null || !niVar.h()) && (niVar == null || !niVar.d() || i22 != 0)) {
                w wVarG = i21 != 0 ? w.JRE25 : ServerProcess.G((ServerProcess) kkVar.f4176c, strM);
                vj vjVar = vj.f5120a;
                if (!vj.c(vjVar, ((ServerProcess) kkVar.f4176c).k0().c(), 2)) {
                    int i23 = i21;
                    int i24 = i22;
                    i4 = 0;
                    str = strM;
                    wVar = wVarG;
                    i10 = i23;
                    i11 = i24;
                    if (i10 == 0) {
                        i12 = i10;
                        i13 = i11;
                        if (!((ServerProcess) kkVar.f4176c).C) {
                            if (((ServerProcess) kkVar.f4176c).k0().k() == xe.k.f35995a) {
                                i14 = 2;
                            } else {
                                i14 = 2;
                            }
                            serverProcess2 = (ServerProcess) kkVar.f4176c;
                            if (!qf.t.c(serverProcess2.f18732c, serverProcess2.l0())) {
                                ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35980a);
                                ((ServerProcess) kkVar.f4176c).f18731b0.j(new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                                ((ServerProcess) kkVar.f4176c).f18735d0.j("Minecraft EULA required");
                                ((ServerProcess) kkVar.f4176c).s0("Minecraft EULA must be accepted by the user before this server can start.", xe.a.f35934c);
                                return vf.r.f34459a;
                            }
                            j5.A(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                            ServerProcess.Z((ServerProcess) kkVar.f4176c);
                            j5.G(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                            ServerProcess.Y((ServerProcess) kkVar.f4176c);
                            if (((ServerProcess) kkVar.f4176c).k0().g() == null) {
                                File fileL1 = ((ServerProcess) kkVar.f4176c).l0();
                                ((ServerProcess) kkVar.f4176c).k0().getClass();
                                af.x2.b(fileL1);
                            }
                            ServerProcess.C((ServerProcess) kkVar.f4176c);
                            if (!((ServerProcess) kkVar.f4176c).C) {
                                str2 = ((ServerProcess) kkVar.f4176c).f18732c.getApplicationInfo().nativeLibraryDir;
                                fileI0 = ((ServerProcess) kkVar.f4176c).i0(wVar);
                                new File(fileI0, "lib/modules").setReadable(true, true);
                                fileArrListFiles = new File(fileI0, "lib").listFiles();
                                if (fileArrListFiles != null) {
                                    length = fileArrListFiles.length;
                                    while (i16 < length) {
                                        fileArrListFiles[i16].setReadable(true, true);
                                    }
                                }
                                ServerProcess.c((ServerProcess) kkVar.f4176c, str);
                                listE = df.q.e(((ServerProcess) kkVar.f4176c).l0());
                                if (listE.isEmpty()) {
                                    list = listE;
                                } else {
                                    list = null;
                                }
                                if (list != null) {
                                    serverProcess3 = (ServerProcess) kkVar.f4176c;
                                    serverProcess3.u0("A server process from an earlier run of McHost is still working in this server's folder (" + wf.m.s0(list, null, null, null, null, 63) + "). Asking it to save and stop first...");
                                    androidx.room.h hVar3 = new androidx.room.h(serverProcess3, 26);
                                    bf.b bVar2 = new bf.b(c0Var);
                                    androidx.room.h hVar4 = new androidx.room.h(serverProcess3, 27);
                                    gVar = serverProcess3.f18728a;
                                    if (gVar.E == null) {
                                        j = 90000;
                                    } else {
                                        j = 90000;
                                    }
                                    af.d0 d0Var2 = new af.d0(serverProcess3, 3);
                                    kkVar.D = c0Var;
                                    kkVar.f4177d = str;
                                    kkVar.f4175b = wVar;
                                    kkVar.G = str2;
                                    kkVar.E = fileI0;
                                    kkVar.F = serverProcess3;
                                    kkVar.f4178e = i12;
                                    kkVar.f4179f = i13;
                                    kkVar.C = 3;
                                    long j11 = j;
                                    wVar3 = wVar;
                                    str5 = str;
                                    objB = df.q.b(list, hVar3, bVar2, hVar4, j11, d0Var2, kkVar);
                                    kkVar = kkVar;
                                    if (objB != aVar) {
                                        serverProcess4 = serverProcess3;
                                        file2 = fileI0;
                                        str6 = str2;
                                        wVar4 = wVar3;
                                        str7 = str5;
                                        list2 = (List) objB;
                                        if (list2.isEmpty()) {
                                            str8 = "The earlier server process has ended.";
                                        } else {
                                            str8 = "The earlier server process could not be ended (" + wf.m.s0(list2, null, null, null, null, 63) + "); the start may fail because the world is still in use.";
                                        }
                                        serverProcess4.u0(str8);
                                        file = file2;
                                        str3 = str6;
                                        str4 = str7;
                                        i15 = i12;
                                        wVar2 = wVar4;
                                    }
                                } else {
                                    c10 = 1;
                                    str3 = str2;
                                    i15 = i12;
                                    wVar2 = wVar;
                                    str4 = str;
                                    file = fileI0;
                                }
                                if (!((ServerProcess) kkVar.f4176c).C) {
                                    if (i15 != 0) {
                                        z2 = c10;
                                    } else {
                                        z2 = i4;
                                    }
                                    iArrK = k(z2, str3, (ServerProcess) kkVar.f4176c, str4, wVar2, file);
                                    i17 = iArrK[i4];
                                    cVar = new bi.c(i17);
                                    serverProcess5 = (ServerProcess) kkVar.f4176c;
                                    synchronized (serverProcess5.f18755p) {
                                        serverProcess5.f18757q = cVar;
                                        serverProcess5.f18753o = i17;
                                        serverProcess5.f18765u = ParcelFileDescriptor.adoptFd(iArrK[c10]);
                                        serverProcess5.f18767v = ParcelFileDescriptor.adoptFd(iArrK[i14]);
                                        serverProcess5.f18769w = ParcelFileDescriptor.adoptFd(iArrK[3]);
                                        ParcelFileDescriptor parcelFileDescriptor7 = serverProcess5.f18765u;
                                        kotlin.jvm.internal.m.c(parcelFileDescriptor7);
                                        serverProcess5.f18759r = new FileOutputStream(parcelFileDescriptor7.getFileDescriptor());
                                        ParcelFileDescriptor parcelFileDescriptor8 = serverProcess5.f18767v;
                                        kotlin.jvm.internal.m.c(parcelFileDescriptor8);
                                        serverProcess5.f18761s = new FileInputStream(parcelFileDescriptor8.getFileDescriptor());
                                        ParcelFileDescriptor parcelFileDescriptor9 = serverProcess5.f18769w;
                                        kotlin.jvm.internal.m.c(parcelFileDescriptor9);
                                        serverProcess5.f18763t = new FileInputStream(parcelFileDescriptor9.getFileDescriptor());
                                        ((ServerProcess) kkVar.f4176c).f18772x0 = SystemClock.elapsedRealtime();
                                        ((ServerProcess) kkVar.f4176c).f18749m = wVar2.f5133a;
                                        ze.i iVar5 = ze.i.f37320a;
                                        xe.g gVarK3 = ((ServerProcess) kkVar.f4176c).k0();
                                        ServerProcess serverProcess12 = (ServerProcess) kkVar.f4176c;
                                        iVar5.c(gVarK3, serverProcess12.f18747l, c10, serverProcess12.f18749m);
                                        ((ServerProcess) kkVar.f4176c).f18774y0 = 0L;
                                        ((ServerProcess) kkVar.f4176c).f18758q0 = null;
                                        ((ServerProcess) kkVar.f4176c).f18760r0.m();
                                        ((ServerProcess) kkVar.f4176c).f18762s0.c();
                                        serverProcess6 = (ServerProcess) kkVar.f4176c;
                                        synchronized (serverProcess6.f18746k0) {
                                            serverProcess6.f18746k0.clear();
                                            ((ServerProcess) kkVar.f4176c).X.j(new xe.j());
                                            ((ServerProcess) kkVar.f4176c).u0("Native process fork-exec complete (PID=" + i17 + ").");
                                            ((ServerProcess) kkVar.f4176c).u0("Opening STDIN/STDOUT/STDERR pipes...");
                                            ag.c cVar4 = null;
                                            ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar4, 1), i14);
                                            ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar4, i4), 2);
                                            i1Var = ((ServerProcess) kkVar.f4176c).K;
                                            if (i1Var != null) {
                                                i1Var.cancel(null);
                                            }
                                            serverProcess7 = (ServerProcess) kkVar.f4176c;
                                            synchronized (serverProcess7.f18755p) {
                                                if (serverProcess7.f18757q == cVar) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                fileOutputStream = serverProcess7.f18759r;
                                                if (fileOutputStream != null) {
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                                ((ServerProcess) kkVar.f4176c).K = ug.e0.D(c0Var, ug.p0.a(), null, new af.n(fileOutputStream, (ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                                ug.e0.D(c0Var, ug.p0.a(), null, new bf.a2((ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                            }
                                        }
                                    }
                                }
                                return vf.r.f34459a;
                            }
                            return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                    serverProcess = (ServerProcess) kkVar.f4176c;
                    kkVar.D = c0Var;
                    kkVar.f4177d = str;
                    kkVar.f4175b = wVar;
                    kkVar.f4178e = i10;
                    kkVar.f4179f = i11;
                    kkVar.C = 2;
                    if (ServerProcess.B(serverProcess, wVar, kkVar) == aVar) {
                        i12 = i10;
                        i13 = i11;
                        if (!((ServerProcess) kkVar.f4176c).C) {
                            if (((ServerProcess) kkVar.f4176c).k0().k() == xe.k.f35995a) {
                                i14 = 2;
                            } else {
                                i14 = 2;
                            }
                            serverProcess2 = (ServerProcess) kkVar.f4176c;
                            if (!qf.t.c(serverProcess2.f18732c, serverProcess2.l0())) {
                                ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35980a);
                                ((ServerProcess) kkVar.f4176c).f18731b0.j(new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                                ((ServerProcess) kkVar.f4176c).f18735d0.j("Minecraft EULA required");
                                ((ServerProcess) kkVar.f4176c).s0("Minecraft EULA must be accepted by the user before this server can start.", xe.a.f35934c);
                                return vf.r.f34459a;
                            }
                            j5.A(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                            ServerProcess.Z((ServerProcess) kkVar.f4176c);
                            j5.G(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                            ServerProcess.Y((ServerProcess) kkVar.f4176c);
                            if (((ServerProcess) kkVar.f4176c).k0().g() == null) {
                                File fileL2 = ((ServerProcess) kkVar.f4176c).l0();
                                ((ServerProcess) kkVar.f4176c).k0().getClass();
                                af.x2.b(fileL2);
                            }
                            ServerProcess.C((ServerProcess) kkVar.f4176c);
                            if (!((ServerProcess) kkVar.f4176c).C) {
                                str2 = ((ServerProcess) kkVar.f4176c).f18732c.getApplicationInfo().nativeLibraryDir;
                                fileI0 = ((ServerProcess) kkVar.f4176c).i0(wVar);
                                new File(fileI0, "lib/modules").setReadable(true, true);
                                fileArrListFiles = new File(fileI0, "lib").listFiles();
                                if (fileArrListFiles != null) {
                                    length = fileArrListFiles.length;
                                    while (i16 < length) {
                                        fileArrListFiles[i16].setReadable(true, true);
                                    }
                                }
                                ServerProcess.c((ServerProcess) kkVar.f4176c, str);
                                listE = df.q.e(((ServerProcess) kkVar.f4176c).l0());
                                if (listE.isEmpty()) {
                                    list = listE;
                                } else {
                                    list = null;
                                }
                                if (list != null) {
                                    serverProcess3 = (ServerProcess) kkVar.f4176c;
                                    serverProcess3.u0("A server process from an earlier run of McHost is still working in this server's folder (" + wf.m.s0(list, null, null, null, null, 63) + "). Asking it to save and stop first...");
                                    androidx.room.h hVar5 = new androidx.room.h(serverProcess3, 26);
                                    bf.b bVar3 = new bf.b(c0Var);
                                    androidx.room.h hVar6 = new androidx.room.h(serverProcess3, 27);
                                    gVar = serverProcess3.f18728a;
                                    if (gVar.E == null) {
                                        j = 90000;
                                    } else {
                                        j = 90000;
                                    }
                                    af.d0 d0Var3 = new af.d0(serverProcess3, 3);
                                    kkVar.D = c0Var;
                                    kkVar.f4177d = str;
                                    kkVar.f4175b = wVar;
                                    kkVar.G = str2;
                                    kkVar.E = fileI0;
                                    kkVar.F = serverProcess3;
                                    kkVar.f4178e = i12;
                                    kkVar.f4179f = i13;
                                    kkVar.C = 3;
                                    long j12 = j;
                                    wVar3 = wVar;
                                    str5 = str;
                                    objB = df.q.b(list, hVar5, bVar3, hVar6, j12, d0Var3, kkVar);
                                    kkVar = kkVar;
                                    if (objB != aVar) {
                                        serverProcess4 = serverProcess3;
                                        file2 = fileI0;
                                        str6 = str2;
                                        wVar4 = wVar3;
                                        str7 = str5;
                                        list2 = (List) objB;
                                        if (list2.isEmpty()) {
                                            str8 = "The earlier server process has ended.";
                                        } else {
                                            str8 = "The earlier server process could not be ended (" + wf.m.s0(list2, null, null, null, null, 63) + "); the start may fail because the world is still in use.";
                                        }
                                        serverProcess4.u0(str8);
                                        file = file2;
                                        str3 = str6;
                                        str4 = str7;
                                        i15 = i12;
                                        wVar2 = wVar4;
                                    }
                                } else {
                                    c10 = 1;
                                    str3 = str2;
                                    i15 = i12;
                                    wVar2 = wVar;
                                    str4 = str;
                                    file = fileI0;
                                }
                                if (!((ServerProcess) kkVar.f4176c).C) {
                                    if (i15 != 0) {
                                        z2 = c10;
                                    } else {
                                        z2 = i4;
                                    }
                                    iArrK = k(z2, str3, (ServerProcess) kkVar.f4176c, str4, wVar2, file);
                                    i17 = iArrK[i4];
                                    cVar = new bi.c(i17);
                                    serverProcess5 = (ServerProcess) kkVar.f4176c;
                                    synchronized (serverProcess5.f18755p) {
                                        serverProcess5.f18757q = cVar;
                                        serverProcess5.f18753o = i17;
                                        serverProcess5.f18765u = ParcelFileDescriptor.adoptFd(iArrK[c10]);
                                        serverProcess5.f18767v = ParcelFileDescriptor.adoptFd(iArrK[i14]);
                                        serverProcess5.f18769w = ParcelFileDescriptor.adoptFd(iArrK[3]);
                                        ParcelFileDescriptor parcelFileDescriptor10 = serverProcess5.f18765u;
                                        kotlin.jvm.internal.m.c(parcelFileDescriptor10);
                                        serverProcess5.f18759r = new FileOutputStream(parcelFileDescriptor10.getFileDescriptor());
                                        ParcelFileDescriptor parcelFileDescriptor11 = serverProcess5.f18767v;
                                        kotlin.jvm.internal.m.c(parcelFileDescriptor11);
                                        serverProcess5.f18761s = new FileInputStream(parcelFileDescriptor11.getFileDescriptor());
                                        ParcelFileDescriptor parcelFileDescriptor12 = serverProcess5.f18769w;
                                        kotlin.jvm.internal.m.c(parcelFileDescriptor12);
                                        serverProcess5.f18763t = new FileInputStream(parcelFileDescriptor12.getFileDescriptor());
                                        ((ServerProcess) kkVar.f4176c).f18772x0 = SystemClock.elapsedRealtime();
                                        ((ServerProcess) kkVar.f4176c).f18749m = wVar2.f5133a;
                                        ze.i iVar6 = ze.i.f37320a;
                                        xe.g gVarK4 = ((ServerProcess) kkVar.f4176c).k0();
                                        ServerProcess serverProcess13 = (ServerProcess) kkVar.f4176c;
                                        iVar6.c(gVarK4, serverProcess13.f18747l, c10, serverProcess13.f18749m);
                                        ((ServerProcess) kkVar.f4176c).f18774y0 = 0L;
                                        ((ServerProcess) kkVar.f4176c).f18758q0 = null;
                                        ((ServerProcess) kkVar.f4176c).f18760r0.m();
                                        ((ServerProcess) kkVar.f4176c).f18762s0.c();
                                        serverProcess6 = (ServerProcess) kkVar.f4176c;
                                        synchronized (serverProcess6.f18746k0) {
                                            serverProcess6.f18746k0.clear();
                                            ((ServerProcess) kkVar.f4176c).X.j(new xe.j());
                                            ((ServerProcess) kkVar.f4176c).u0("Native process fork-exec complete (PID=" + i17 + ").");
                                            ((ServerProcess) kkVar.f4176c).u0("Opening STDIN/STDOUT/STDERR pipes...");
                                            ag.c cVar5 = null;
                                            ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar5, 1), i14);
                                            ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar5, i4), 2);
                                            i1Var = ((ServerProcess) kkVar.f4176c).K;
                                            if (i1Var != null) {
                                                i1Var.cancel(null);
                                            }
                                            serverProcess7 = (ServerProcess) kkVar.f4176c;
                                            synchronized (serverProcess7.f18755p) {
                                                if (serverProcess7.f18757q == cVar) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                fileOutputStream = serverProcess7.f18759r;
                                                if (fileOutputStream != null) {
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                                ((ServerProcess) kkVar.f4176c).K = ug.e0.D(c0Var, ug.p0.a(), null, new af.n(fileOutputStream, (ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                                ug.e0.D(c0Var, ug.p0.a(), null, new bf.a2((ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                            }
                                        }
                                    }
                                }
                                return vf.r.f34459a;
                            }
                            return vf.r.f34459a;
                        }
                        return vf.r.f34459a;
                    }
                    return vf.r.f34459a;
                }
                i4 = 0;
                ((ServerProcess) kkVar.f4176c).u0("Finishing the downloads started when this server was created...");
                String strC2 = ((ServerProcess) kkVar.f4176c).k0().c();
                kkVar.D = c0Var;
                kkVar.f4177d = strM;
                kkVar.f4175b = wVarG;
                kkVar.f4178e = i21;
                kkVar.f4179f = i22;
                kkVar.C = 1;
                w wVar5 = wVarG;
                int i25 = i21;
                int i26 = i22;
                if (vjVar.a(strC2, 600000L, null, "Bedrock plugins", kkVar) != aVar) {
                    str = strM;
                    wVar = wVar5;
                    i10 = i25;
                    i11 = i26;
                }
                return aVar;
            }
            ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35983d);
            ((ServerProcess) kkVar.f4176c).f18731b0.j(new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
            ((ServerProcess) kkVar.f4176c).f18735d0.j("Server files not ready");
            ((ServerProcess) kkVar.f4176c).s0(niVar.g(), xe.a.f35935d);
            return vf.r.f34459a;
            if (((ServerProcess) kkVar.f4176c).k0().k() == xe.k.f35995a && ((ServerProcess) kkVar.f4176c).k0().g() == null) {
                sg.i iVar7 = f.f3643a;
                File filesDir2 = ((ServerProcess) kkVar.f4176c).f18732c.getFilesDir();
                kotlin.jvm.internal.m.e(filesDir2, "getFilesDir(...)");
                File parentFile = ((ServerProcess) kkVar.f4176c).l0().getParentFile();
                if (parentFile == null) {
                    parentFile = ((ServerProcess) kkVar.f4176c).l0();
                }
                f.j(filesDir2, parentFile, ((ServerProcess) kkVar.f4176c).l0());
            }
            if (i10 == 0) {
                i12 = i10;
                i13 = i11;
                if (!((ServerProcess) kkVar.f4176c).C) {
                    if (((ServerProcess) kkVar.f4176c).k0().k() == xe.k.f35995a) {
                        i14 = 2;
                    } else {
                        i14 = 2;
                    }
                    serverProcess2 = (ServerProcess) kkVar.f4176c;
                    if (!qf.t.c(serverProcess2.f18732c, serverProcess2.l0())) {
                        ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35980a);
                        ((ServerProcess) kkVar.f4176c).f18731b0.j(new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                        ((ServerProcess) kkVar.f4176c).f18735d0.j("Minecraft EULA required");
                        ((ServerProcess) kkVar.f4176c).s0("Minecraft EULA must be accepted by the user before this server can start.", xe.a.f35934c);
                        return vf.r.f34459a;
                    }
                    j5.A(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                    ServerProcess.Z((ServerProcess) kkVar.f4176c);
                    j5.G(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                    ServerProcess.Y((ServerProcess) kkVar.f4176c);
                    if (((ServerProcess) kkVar.f4176c).k0().g() == null) {
                        File fileL3 = ((ServerProcess) kkVar.f4176c).l0();
                        ((ServerProcess) kkVar.f4176c).k0().getClass();
                        af.x2.b(fileL3);
                    }
                    ServerProcess.C((ServerProcess) kkVar.f4176c);
                    if (!((ServerProcess) kkVar.f4176c).C) {
                        str2 = ((ServerProcess) kkVar.f4176c).f18732c.getApplicationInfo().nativeLibraryDir;
                        fileI0 = ((ServerProcess) kkVar.f4176c).i0(wVar);
                        new File(fileI0, "lib/modules").setReadable(true, true);
                        fileArrListFiles = new File(fileI0, "lib").listFiles();
                        if (fileArrListFiles != null) {
                            length = fileArrListFiles.length;
                            while (i16 < length) {
                                fileArrListFiles[i16].setReadable(true, true);
                            }
                        }
                        ServerProcess.c((ServerProcess) kkVar.f4176c, str);
                        listE = df.q.e(((ServerProcess) kkVar.f4176c).l0());
                        if (listE.isEmpty()) {
                            list = listE;
                        } else {
                            list = null;
                        }
                        if (list != null) {
                            serverProcess3 = (ServerProcess) kkVar.f4176c;
                            serverProcess3.u0("A server process from an earlier run of McHost is still working in this server's folder (" + wf.m.s0(list, null, null, null, null, 63) + "). Asking it to save and stop first...");
                            androidx.room.h hVar7 = new androidx.room.h(serverProcess3, 26);
                            bf.b bVar4 = new bf.b(c0Var);
                            androidx.room.h hVar8 = new androidx.room.h(serverProcess3, 27);
                            gVar = serverProcess3.f18728a;
                            if (gVar.E == null) {
                                j = 90000;
                            } else {
                                j = 90000;
                            }
                            af.d0 d0Var4 = new af.d0(serverProcess3, 3);
                            kkVar.D = c0Var;
                            kkVar.f4177d = str;
                            kkVar.f4175b = wVar;
                            kkVar.G = str2;
                            kkVar.E = fileI0;
                            kkVar.F = serverProcess3;
                            kkVar.f4178e = i12;
                            kkVar.f4179f = i13;
                            kkVar.C = 3;
                            long j13 = j;
                            wVar3 = wVar;
                            str5 = str;
                            objB = df.q.b(list, hVar7, bVar4, hVar8, j13, d0Var4, kkVar);
                            kkVar = kkVar;
                            if (objB != aVar) {
                                serverProcess4 = serverProcess3;
                                file2 = fileI0;
                                str6 = str2;
                                wVar4 = wVar3;
                                str7 = str5;
                                list2 = (List) objB;
                                if (list2.isEmpty()) {
                                    str8 = "The earlier server process has ended.";
                                } else {
                                    str8 = "The earlier server process could not be ended (" + wf.m.s0(list2, null, null, null, null, 63) + "); the start may fail because the world is still in use.";
                                }
                                serverProcess4.u0(str8);
                                file = file2;
                                str3 = str6;
                                str4 = str7;
                                i15 = i12;
                                wVar2 = wVar4;
                            }
                            return aVar;
                        }
                        c10 = 1;
                        str3 = str2;
                        i15 = i12;
                        wVar2 = wVar;
                        str4 = str;
                        file = fileI0;
                        if (!((ServerProcess) kkVar.f4176c).C) {
                            if (i15 != 0) {
                                z2 = c10;
                            } else {
                                z2 = i4;
                            }
                            iArrK = k(z2, str3, (ServerProcess) kkVar.f4176c, str4, wVar2, file);
                            i17 = iArrK[i4];
                            cVar = new bi.c(i17);
                            serverProcess5 = (ServerProcess) kkVar.f4176c;
                            synchronized (serverProcess5.f18755p) {
                                serverProcess5.f18757q = cVar;
                                serverProcess5.f18753o = i17;
                                serverProcess5.f18765u = ParcelFileDescriptor.adoptFd(iArrK[c10]);
                                serverProcess5.f18767v = ParcelFileDescriptor.adoptFd(iArrK[i14]);
                                serverProcess5.f18769w = ParcelFileDescriptor.adoptFd(iArrK[3]);
                                ParcelFileDescriptor parcelFileDescriptor13 = serverProcess5.f18765u;
                                kotlin.jvm.internal.m.c(parcelFileDescriptor13);
                                serverProcess5.f18759r = new FileOutputStream(parcelFileDescriptor13.getFileDescriptor());
                                ParcelFileDescriptor parcelFileDescriptor14 = serverProcess5.f18767v;
                                kotlin.jvm.internal.m.c(parcelFileDescriptor14);
                                serverProcess5.f18761s = new FileInputStream(parcelFileDescriptor14.getFileDescriptor());
                                ParcelFileDescriptor parcelFileDescriptor15 = serverProcess5.f18769w;
                                kotlin.jvm.internal.m.c(parcelFileDescriptor15);
                                serverProcess5.f18763t = new FileInputStream(parcelFileDescriptor15.getFileDescriptor());
                                ((ServerProcess) kkVar.f4176c).f18772x0 = SystemClock.elapsedRealtime();
                                ((ServerProcess) kkVar.f4176c).f18749m = wVar2.f5133a;
                                ze.i iVar8 = ze.i.f37320a;
                                xe.g gVarK5 = ((ServerProcess) kkVar.f4176c).k0();
                                ServerProcess serverProcess14 = (ServerProcess) kkVar.f4176c;
                                iVar8.c(gVarK5, serverProcess14.f18747l, c10, serverProcess14.f18749m);
                                ((ServerProcess) kkVar.f4176c).f18774y0 = 0L;
                                ((ServerProcess) kkVar.f4176c).f18758q0 = null;
                                ((ServerProcess) kkVar.f4176c).f18760r0.m();
                                ((ServerProcess) kkVar.f4176c).f18762s0.c();
                                serverProcess6 = (ServerProcess) kkVar.f4176c;
                                synchronized (serverProcess6.f18746k0) {
                                    serverProcess6.f18746k0.clear();
                                    ((ServerProcess) kkVar.f4176c).X.j(new xe.j());
                                    ((ServerProcess) kkVar.f4176c).u0("Native process fork-exec complete (PID=" + i17 + ").");
                                    ((ServerProcess) kkVar.f4176c).u0("Opening STDIN/STDOUT/STDERR pipes...");
                                    ag.c cVar6 = null;
                                    ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar6, 1), i14);
                                    ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar6, i4), 2);
                                    i1Var = ((ServerProcess) kkVar.f4176c).K;
                                    if (i1Var != null) {
                                        i1Var.cancel(null);
                                    }
                                    serverProcess7 = (ServerProcess) kkVar.f4176c;
                                    synchronized (serverProcess7.f18755p) {
                                        if (serverProcess7.f18757q == cVar) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        fileOutputStream = serverProcess7.f18759r;
                                        if (fileOutputStream != null) {
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        ((ServerProcess) kkVar.f4176c).K = ug.e0.D(c0Var, ug.p0.a(), null, new af.n(fileOutputStream, (ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                        ug.e0.D(c0Var, ug.p0.a(), null, new bf.a2((ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                    }
                                }
                            }
                        }
                        return vf.r.f34459a;
                    }
                    return vf.r.f34459a;
                }
                return vf.r.f34459a;
            }
            serverProcess = (ServerProcess) kkVar.f4176c;
            kkVar.D = c0Var;
            kkVar.f4177d = str;
            kkVar.f4175b = wVar;
            kkVar.f4178e = i10;
            kkVar.f4179f = i11;
            kkVar.C = 2;
            if (ServerProcess.B(serverProcess, wVar, kkVar) == aVar) {
                i12 = i10;
                i13 = i11;
                if (!((ServerProcess) kkVar.f4176c).C) {
                    if (((ServerProcess) kkVar.f4176c).k0().k() == xe.k.f35995a) {
                        i14 = 2;
                    } else {
                        i14 = 2;
                    }
                    serverProcess2 = (ServerProcess) kkVar.f4176c;
                    if (!qf.t.c(serverProcess2.f18732c, serverProcess2.l0())) {
                        ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35980a);
                        ((ServerProcess) kkVar.f4176c).f18731b0.j(new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                        ((ServerProcess) kkVar.f4176c).f18735d0.j("Minecraft EULA required");
                        ((ServerProcess) kkVar.f4176c).s0("Minecraft EULA must be accepted by the user before this server can start.", xe.a.f35934c);
                        return vf.r.f34459a;
                    }
                    j5.A(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                    ServerProcess.Z((ServerProcess) kkVar.f4176c);
                    j5.G(((ServerProcess) kkVar.f4176c).l0(), ((ServerProcess) kkVar.f4176c).f18738f);
                    ServerProcess.Y((ServerProcess) kkVar.f4176c);
                    if (((ServerProcess) kkVar.f4176c).k0().g() == null) {
                        File fileL4 = ((ServerProcess) kkVar.f4176c).l0();
                        ((ServerProcess) kkVar.f4176c).k0().getClass();
                        af.x2.b(fileL4);
                    }
                    ServerProcess.C((ServerProcess) kkVar.f4176c);
                    if (!((ServerProcess) kkVar.f4176c).C) {
                        str2 = ((ServerProcess) kkVar.f4176c).f18732c.getApplicationInfo().nativeLibraryDir;
                        fileI0 = ((ServerProcess) kkVar.f4176c).i0(wVar);
                        new File(fileI0, "lib/modules").setReadable(true, true);
                        fileArrListFiles = new File(fileI0, "lib").listFiles();
                        if (fileArrListFiles != null) {
                            length = fileArrListFiles.length;
                            while (i16 < length) {
                                fileArrListFiles[i16].setReadable(true, true);
                            }
                        }
                        ServerProcess.c((ServerProcess) kkVar.f4176c, str);
                        listE = df.q.e(((ServerProcess) kkVar.f4176c).l0());
                        if (listE.isEmpty()) {
                            list = listE;
                        } else {
                            list = null;
                        }
                        if (list != null) {
                            serverProcess3 = (ServerProcess) kkVar.f4176c;
                            serverProcess3.u0("A server process from an earlier run of McHost is still working in this server's folder (" + wf.m.s0(list, null, null, null, null, 63) + "). Asking it to save and stop first...");
                            androidx.room.h hVar9 = new androidx.room.h(serverProcess3, 26);
                            bf.b bVar5 = new bf.b(c0Var);
                            androidx.room.h hVar10 = new androidx.room.h(serverProcess3, 27);
                            gVar = serverProcess3.f18728a;
                            if (gVar.E == null) {
                                j = 90000;
                            } else {
                                j = 90000;
                            }
                            af.d0 d0Var5 = new af.d0(serverProcess3, 3);
                            kkVar.D = c0Var;
                            kkVar.f4177d = str;
                            kkVar.f4175b = wVar;
                            kkVar.G = str2;
                            kkVar.E = fileI0;
                            kkVar.F = serverProcess3;
                            kkVar.f4178e = i12;
                            kkVar.f4179f = i13;
                            kkVar.C = 3;
                            long j14 = j;
                            wVar3 = wVar;
                            str5 = str;
                            objB = df.q.b(list, hVar9, bVar5, hVar10, j14, d0Var5, kkVar);
                            kkVar = kkVar;
                            if (objB != aVar) {
                                serverProcess4 = serverProcess3;
                                file2 = fileI0;
                                str6 = str2;
                                wVar4 = wVar3;
                                str7 = str5;
                                list2 = (List) objB;
                                if (list2.isEmpty()) {
                                    str8 = "The earlier server process has ended.";
                                } else {
                                    str8 = "The earlier server process could not be ended (" + wf.m.s0(list2, null, null, null, null, 63) + "); the start may fail because the world is still in use.";
                                }
                                serverProcess4.u0(str8);
                                file = file2;
                                str3 = str6;
                                str4 = str7;
                                i15 = i12;
                                wVar2 = wVar4;
                            }
                        } else {
                            c10 = 1;
                            str3 = str2;
                            i15 = i12;
                            wVar2 = wVar;
                            str4 = str;
                            file = fileI0;
                        }
                        if (!((ServerProcess) kkVar.f4176c).C) {
                            if (i15 != 0) {
                                z2 = c10;
                            } else {
                                z2 = i4;
                            }
                            iArrK = k(z2, str3, (ServerProcess) kkVar.f4176c, str4, wVar2, file);
                            i17 = iArrK[i4];
                            cVar = new bi.c(i17);
                            serverProcess5 = (ServerProcess) kkVar.f4176c;
                            synchronized (serverProcess5.f18755p) {
                                serverProcess5.f18757q = cVar;
                                serverProcess5.f18753o = i17;
                                serverProcess5.f18765u = ParcelFileDescriptor.adoptFd(iArrK[c10]);
                                serverProcess5.f18767v = ParcelFileDescriptor.adoptFd(iArrK[i14]);
                                serverProcess5.f18769w = ParcelFileDescriptor.adoptFd(iArrK[3]);
                                ParcelFileDescriptor parcelFileDescriptor16 = serverProcess5.f18765u;
                                kotlin.jvm.internal.m.c(parcelFileDescriptor16);
                                serverProcess5.f18759r = new FileOutputStream(parcelFileDescriptor16.getFileDescriptor());
                                ParcelFileDescriptor parcelFileDescriptor17 = serverProcess5.f18767v;
                                kotlin.jvm.internal.m.c(parcelFileDescriptor17);
                                serverProcess5.f18761s = new FileInputStream(parcelFileDescriptor17.getFileDescriptor());
                                ParcelFileDescriptor parcelFileDescriptor18 = serverProcess5.f18769w;
                                kotlin.jvm.internal.m.c(parcelFileDescriptor18);
                                serverProcess5.f18763t = new FileInputStream(parcelFileDescriptor18.getFileDescriptor());
                                ((ServerProcess) kkVar.f4176c).f18772x0 = SystemClock.elapsedRealtime();
                                ((ServerProcess) kkVar.f4176c).f18749m = wVar2.f5133a;
                                ze.i iVar9 = ze.i.f37320a;
                                xe.g gVarK6 = ((ServerProcess) kkVar.f4176c).k0();
                                ServerProcess serverProcess15 = (ServerProcess) kkVar.f4176c;
                                iVar9.c(gVarK6, serverProcess15.f18747l, c10, serverProcess15.f18749m);
                                ((ServerProcess) kkVar.f4176c).f18774y0 = 0L;
                                ((ServerProcess) kkVar.f4176c).f18758q0 = null;
                                ((ServerProcess) kkVar.f4176c).f18760r0.m();
                                ((ServerProcess) kkVar.f4176c).f18762s0.c();
                                serverProcess6 = (ServerProcess) kkVar.f4176c;
                                synchronized (serverProcess6.f18746k0) {
                                    serverProcess6.f18746k0.clear();
                                    ((ServerProcess) kkVar.f4176c).X.j(new xe.j());
                                    ((ServerProcess) kkVar.f4176c).u0("Native process fork-exec complete (PID=" + i17 + ").");
                                    ((ServerProcess) kkVar.f4176c).u0("Opening STDIN/STDOUT/STDERR pipes...");
                                    ag.c cVar7 = null;
                                    ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar7, 1), i14);
                                    ug.e0.D(c0Var, ug.p0.a(), null, new df.x1((ServerProcess) kkVar.f4176c, cVar7, i4), 2);
                                    i1Var = ((ServerProcess) kkVar.f4176c).K;
                                    if (i1Var != null) {
                                        i1Var.cancel(null);
                                    }
                                    serverProcess7 = (ServerProcess) kkVar.f4176c;
                                    synchronized (serverProcess7.f18755p) {
                                        if (serverProcess7.f18757q == cVar) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        fileOutputStream = serverProcess7.f18759r;
                                        if (fileOutputStream != null) {
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        ((ServerProcess) kkVar.f4176c).K = ug.e0.D(c0Var, ug.p0.a(), null, new af.n(fileOutputStream, (ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                        ug.e0.D(c0Var, ug.p0.a(), null, new bf.a2((ServerProcess) kkVar.f4176c, cVar, i17, null), 2);
                                    }
                                }
                            }
                        }
                        return vf.r.f34459a;
                    }
                    return vf.r.f34459a;
                }
                return vf.r.f34459a;
            }
            return aVar;
        } catch (CancellationException e12) {
            e = e12;
            if (((ServerProcess) kkVar.f4176c).C) {
                throw e;
            }
            ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35980a);
            ((ServerProcess) kkVar.f4176c).f18731b0.j(new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
            ((ServerProcess) kkVar.f4176c).f18735d0.j("Stopped");
        } catch (Exception e13) {
            e = e13;
            ze.i iVar10 = ze.i.f37320a;
            xe.g gVarK7 = ((ServerProcess) kkVar.f4176c).k0();
            String str11 = e.getClass().getSimpleName() + ": " + e.getMessage();
            String str12 = ((ServerProcess) kkVar.f4176c).f18747l;
            ze.m mVar2 = ze.m.f37368a;
            ze.i.a(gVarK7, "START_JVM", "INSTALL_FAILED", str11, str12, 0, ze.m.b(e), 0, null, null, null, 1952);
            ((ServerProcess) kkVar.f4176c).s0("Boot error: " + e.getMessage(), xe.a.f35935d);
            ((ServerProcess) kkVar.f4176c).V.j(xe.i.f35983d);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x056b  */
    /* JADX WARN: Code duplicated, block: B:230:0x0779  */
    /* JADX WARN: Code duplicated, block: B:35:0x0136  */
    /* JADX WARN: Code duplicated, block: B:52:0x017c  */
    /* JADX WARN: Instruction removed from duplicated block: B:230:0x0779, please report this as an issue */
    public static final int[] k(boolean z2, String str, ServerProcess serverProcess, String str2, w wVar, File file) throws NoSuchAlgorithmException, IOException {
        int i4;
        File file2;
        Iterable iterableG;
        String str3;
        df.m0 m0VarG;
        Object objI;
        String str4;
        String string;
        File fileV;
        df.p1 p1Var;
        Object objI2;
        String str5;
        ArrayList arrayList;
        String str6;
        df.n0 n0Var;
        df.n0 n0Var2;
        List listI0;
        File file3;
        String str7;
        String str8;
        wf.t tVar = wf.t.f35060a;
        if (z2) {
            kotlin.jvm.internal.m.c(str);
            File file4 = new File(str, "libpumpkin.so");
            File file5 = new File(str, "libpumpkin.so");
            if (!file5.isFile() || file5.length() <= 1000000) {
                throw new IllegalStateException("The light server (Pumpkin) is not part of this build of McHost.");
            }
            File serverDir = serverProcess.f18730b;
            xe.g config = serverProcess.f18728a;
            kotlin.jvm.internal.m.f(serverDir, "serverDir");
            kotlin.jvm.internal.m.f(config, "config");
            serverDir.mkdirs();
            File file6 = new File(serverDir, "pumpkin.toml");
            File file7 = new File(serverDir, "pumpkin.toml.part");
            boolean z8 = config.f35966n;
            boolean z10 = config.f35967o;
            int iN = l3.n(config.f35961h, 2, 32);
            int iN2 = l3.n(config.f35962i, 2, iN);
            int iN3 = l3.n(config.j, 1, 100);
            String str9 = config.f35965m;
            if (sg.k.s0(str9)) {
                str9 = "A Minecraft Server";
            }
            StringBuilder sb2 = new StringBuilder("\"");
            String strU = sg.r.U(sg.r.V(sg.r.V(str9, "\\", "\\\\"), "\"", "\\\""), '\n', ' ');
            StringBuilder sb3 = new StringBuilder();
            int length = strU.length();
            int i10 = 0;
            while (i10 < length) {
                int i11 = length;
                char cCharAt = strU.charAt(i10);
                String str10 = strU;
                if (kotlin.jvm.internal.m.g(cCharAt, 32) >= 0) {
                    sb3.append(cCharAt);
                }
                i10++;
                length = i11;
                strU = str10;
            }
            sb2.append(sg.k.T0(200, sb3.toString()));
            sb2.append('\"');
            String string2 = sb2.toString();
            StringBuilder sb4 = new StringBuilder();
            StringBuilder sb5 = new StringBuilder("\n            default_difficulty = \"");
            String str11 = config.f35964l;
            Locale locale = Locale.ROOT;
            String lowerCase = str11.toLowerCase(locale);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -58612657) {
                if (iHashCode != 3105794) {
                    if (iHashCode == 3195115 && lowerCase.equals("hard")) {
                        str7 = "Hard";
                    } else {
                        str7 = "Normal";
                    }
                } else if (lowerCase.equals("easy")) {
                    str7 = "Easy";
                } else {
                    str7 = "Normal";
                }
            } else if (lowerCase.equals("peaceful")) {
                str7 = "Peaceful";
            } else {
                str7 = "Normal";
            }
            sb5.append(str7);
            sb5.append("\"\n            default_gamemode = \"");
            String lowerCase2 = config.f35963k.toLowerCase(locale);
            kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
            int iHashCode2 = lowerCase2.hashCode();
            if (iHashCode2 != -1684593425) {
                if (iHashCode2 != -694094064) {
                    if (iHashCode2 == 1820422063 && lowerCase2.equals("creative")) {
                        str8 = "Creative";
                    } else {
                        str8 = "Survival";
                    }
                } else if (lowerCase2.equals("adventure")) {
                    str8 = "Adventure";
                } else {
                    str8 = "Survival";
                }
            } else if (lowerCase2.equals("spectator")) {
                str8 = "Spectator";
            } else {
                str8 = "Survival";
            }
            sb5.append(str8);
            sb5.append("\"\n            hardcore = ");
            sb5.append(config.f35969q);
            sb5.append("\n            white_list = ");
            sb5.append(z10);
            sb5.append("\n            enforce_whitelist = ");
            sb5.append(z10);
            sb5.append("\n\n            [logging]\n            color = false\n\n            [commands]\n            use_console = true\n            use_tty = false\n\n            [networking.java]\n            enabled = true\n            address = \"0.0.0.0:");
            sb5.append(config.f35959f);
            sb5.append("\"\n            online_mode = ");
            sb5.append(z8);
            sb5.append("\n            max_players = ");
            sb5.append(iN3);
            sb5.append("\n            view_distance = ");
            sb5.append(iN);
            sb5.append("\n            simulation_distance = ");
            l.c.u(sb5, iN2, "\n            motd = ", string2, "\n\n            [networking.bedrock]\n            enabled = true\n            online_mode = ");
            sb5.append(z8);
            sb5.append("\n            max_players = ");
            sb5.append(iN3);
            sb5.append("\n            view_distance = ");
            sb5.append(iN);
            sb5.append("\n            simulation_distance = ");
            sb5.append(iN2);
            sb5.append("\n            motd = ");
            sb5.append(string2);
            sb5.append("\n\n            [networking.bedrock.nethernet]\n            enabled = true\n            address = \"0.0.0.0:19132\"\n\n            [update_checker]\n            enabled = false\n\n            [telemetry]\n            enabled = false\n        ");
            sb4.append(sg.l.I(sb5.toString()));
            sb4.append('\n');
            hg.l.H(file7, sb4.toString());
            if (!file7.renameTo(file6)) {
                file6.delete();
                if (!file7.renameTo(file6)) {
                    throw new IllegalStateException("Cannot write pumpkin.toml");
                }
            }
            long jA = df.c.a();
            String[] strArr = {"HOME=" + serverProcess.f18730b.getAbsolutePath(), "TMPDIR=" + ((File) serverProcess.f18750m0.getValue()).getAbsolutePath(), "PATH=/system/bin:/system/xbin", "NO_COLOR=1"};
            NativeProcess nativeProcess = NativeProcess.f18789a;
            String absolutePath = file4.getAbsolutePath();
            kotlin.jvm.internal.m.e(absolutePath, "getAbsolutePath(...)");
            String absolutePath2 = serverProcess.f18730b.getAbsolutePath();
            kotlin.jvm.internal.m.e(absolutePath2, "getAbsolutePath(...)");
            int[] iArrNativeForkExec = nativeProcess.nativeForkExec(absolutePath, new String[0], strArr, absolutePath2, false);
            if (iArrNativeForkExec == null) {
                throw new IllegalStateException("Process launch failed");
            }
            serverProcess.u0("Launch mode: Pumpkin 0.2.2 for Minecraft 26.3 (experimental light server, no Java).");
            String group = df.c.b(Integer.valueOf(iArrNativeForkExec[0]));
            if (jA <= 0) {
                kotlin.jvm.internal.m.f(group, "group");
                if (!df.c.f19777a.contains(group)) {
                    return iArrNativeForkExec;
                }
            }
            serverProcess.u0("CPU group of the server: " + group + " (waited " + jA + " ms).");
            return iArrNativeForkExec;
        }
        File file8 = (File) serverProcess.f18750m0.getValue();
        File fileA = ServerProcess.A(serverProcess);
        df.p1 p1VarE = ServerProcess.E(serverProcess, str2);
        qf.j5 j5VarL = qf.t.l(serverProcess.f18732c, serverProcess.f18728a.f35960g, p1VarE.f20109c);
        int i12 = j5VarL.f30758a;
        int i13 = j5VarL.f30759b;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        qf.x xVarD = qf.t.d();
        if (iAvailableProcessors < 1) {
            iAvailableProcessors = 1;
        }
        int iN4 = l3.n(iAvailableProcessors, 1, 4);
        int iN5 = l3.n(iAvailableProcessors, 1, 2);
        serverProcess.u0("CPU performance profile: " + xVarD.f31110g + '.');
        serverProcess.u0("Server CPU scheduling left to Android scheduler (" + iAvailableProcessors + " logical cores visible).");
        StringBuilder sb6 = new StringBuilder("Memory profile: Xmx=");
        sb6.append(i12);
        sb6.append("MB, Xms=");
        sb6.append(i13);
        sb6.append("MB, available=");
        sb6.append(j5VarL.f30760c);
        sb6.append("MB, total=");
        sb6.append(j5VarL.f30761d);
        sb6.append("MB, mode=");
        sb6.append(p1VarE.f20109c ? "heavy modpack" : "standard");
        sb6.append('.');
        serverProcess.u0(sb6.toString());
        String[] strArrA = df.m1.a(file8, iAvailableProcessors, iN4, iN5);
        ArrayList arrayList2 = new ArrayList();
        for (int i14 = 0; i14 < 30; i14++) {
            String str12 = strArrA[i14];
            if (serverProcess.f18728a.E == null || !sg.r.Y(str12, "-Dpaper.", false)) {
                arrayList2.add(str12);
            }
        }
        if (serverProcess.f18728a.E != null) {
            File serverDir2 = serverProcess.f18730b;
            long j = j5VarL.f30761d;
            kotlin.jvm.internal.m.f(serverDir2, "serverDir");
            xf.b bVarR = th.r();
            bVarR.add("-Dfml.readTimeout=180");
            bVarR.add("-Dlog4j2.formatMsgNoLookups=true");
            Set set = q4.f4663a;
            bVarR.addAll((new File(serverDir2, ".mchost-forge1122.json").isFile() && new File(serverDir2, "mchost-log4j2.xml").isFile()) ? th.E("-Dlog4j.configurationFile=mchost-log4j2.xml") : tVar);
            if (i12 < 3072 || (1 <= j && j < 4097)) {
                bVarR.add("-XX:SoftRefLRUPolicyMSPerMB=10");
            }
            sg.i iVar = gk.f3826a;
            File file9 = new File(serverDir2, ".mchost-author-jvm.txt");
            if (!file9.isFile() || file9.length() > 8192) {
                i4 = i12;
                file2 = file8;
                listI0 = tVar;
            } else {
                ArrayList arrayListZ = hg.l.z(file9);
                ArrayList arrayList3 = new ArrayList(wf.n.T(arrayListZ, 10));
                int size = arrayListZ.size();
                int i15 = 0;
                while (i15 < size) {
                    Object obj = arrayListZ.get(i15);
                    i15++;
                    arrayList3.add(sg.k.V0((String) obj).toString());
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i16 = 0;
                while (i16 < size2) {
                    Object obj2 = arrayList3.get(i16);
                    i16++;
                    String str13 = (String) obj2;
                    int i17 = i12;
                    if (gk.f3827b.e(str13)) {
                        file3 = file8;
                        if (!gk.f3828c.contains(sg.k.P0(str13, '='))) {
                            arrayList4.add(obj2);
                        }
                    } else {
                        file3 = file8;
                    }
                    i12 = i17;
                    file8 = file3;
                }
                i4 = i12;
                file2 = file8;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList4.size();
                int i18 = 0;
                while (i18 < size3) {
                    Object obj3 = arrayList4.get(i18);
                    i18++;
                    if (hashSet.add(sg.k.P0((String) obj3, '='))) {
                        arrayList5.add(obj3);
                    }
                }
                listI0 = wf.m.I0(arrayList5, 32);
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : listI0) {
                String str14 = (String) obj4;
                if (!bVarR.isEmpty()) {
                    ListIterator listIterator = bVarR.listIterator(0);
                    while (true) {
                        s1.q qVar = (s1.q) listIterator;
                        if (qVar.hasNext()) {
                            if (sg.k.P0((String) qVar.next(), '=').equals(sg.k.P0(str14, '='))) {
                            }
                        }
                    }
                }
                arrayList6.add(obj4);
            }
            bVarR.addAll(arrayList6);
            iterableG = th.g(bVarR);
        } else {
            i4 = i12;
            file2 = file8;
            iterableG = tVar;
        }
        String[] strArrH = ServerProcess.h(serverProcess, (String[]) wf.m.A0(iterableG, arrayList2).toArray(new String[0]), wVar);
        kotlin.jvm.internal.m.c(str);
        String strF = ServerProcess.f(serverProcess, fileA, str, file, wVar);
        if (wVar == w.JRE25) {
            xe.g gVar = serverProcess.f18728a;
            if (gVar.f35958e == xe.k.f35995a && gVar.E == null) {
                str3 = str2;
                if (!sg.r.Y(str3, "@", false) && kotlin.jvm.internal.m.a(wf.m.m0(p1VarE.f20107a), "-jar")) {
                    df.u0 u0Var = df.u0.f20196a;
                    m0VarG = df.u0.g(serverProcess.f18730b, str3);
                }
            } else {
                str3 = str2;
            }
            m0VarG = null;
        } else {
            str3 = str2;
            m0VarG = null;
        }
        if (m0VarG != null) {
            try {
                df.u0 u0Var2 = df.u0.f20196a;
                File file10 = serverProcess.f18730b;
                List listU = wf.l.U(strArrH);
                File file11 = new File(file, "EXTRACTED");
                if (!file11.isFile()) {
                    file11 = null;
                }
                if (file11 == null || (string = sg.k.V0(hg.l.A(file11)).toString()) == null) {
                    string = "";
                }
                objI = df.u0.m(file10, str3, m0VarG, listU, string);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str4 = (String) objI;
        } else {
            str4 = null;
        }
        ArrayList arrayListA0 = m0VarG != null ? wf.m.A0(wf.m.g0(2, p1VarE.f20107a), th.F("-cp", wf.m.s0(m0VarG.f20037a, ":", null, null, new df.n1(9), 30), m0VarG.f20038b)) : null;
        if (str4 == null || serverProcess.N) {
            fileV = null;
        } else {
            df.u0 u0Var3 = df.u0.f20196a;
            fileV = df.u0.v(serverProcess.f18732c, serverProcess.f18728a.f35954a, str4);
        }
        serverProcess.M = (fileV == null || arrayListA0 == null) ? false : true;
        serverProcess.O = false;
        if (serverProcess.M) {
            StringBuilder sb7 = new StringBuilder("-XX:AOTCache=");
            kotlin.jvm.internal.m.c(fileV);
            sb7.append(fileV.getAbsolutePath());
            List listF = th.F("-XX:AOTMode=auto", sb7.toString());
            kotlin.jvm.internal.m.c(arrayListA0);
            p1Var = new df.p1(wf.m.A0(arrayListA0, listF), "Paper with Java start cache", p1VarE.f20109c, null);
        } else {
            p1Var = p1VarE;
        }
        File file12 = file2;
        String[] strArrD = ServerProcess.d(serverProcess, str, file, wVar, file12, i4, i13, strArrH, p1Var);
        df.p1 p1Var2 = p1Var;
        String[] strArrE = ServerProcess.e(serverProcess, str, file, file12, strF, wVar);
        File fileE = l5.e(serverProcess.f18732c, wVar);
        if (fileE == null) {
            throw new IllegalStateException(l.c.f(wVar.f5133a, " launcher not found", new StringBuilder("Java ")));
        }
        try {
            objI2 = Os.readlink("/proc/self/fd/0");
        } catch (Throwable th3) {
            objI2 = n5.i(th3);
        }
        if (vf.i.b(objI2) != null) {
            objI2 = "closed";
        }
        if (kotlin.jvm.internal.m.a((String) objI2, "/dev/null")) {
            objI2 = null;
        }
        String str15 = (String) objI2;
        if (str15 != null) {
            serverProcess.u0("Note: app stdin is " + str15 + '.');
        }
        if (serverProcess.M || str4 == null || arrayListA0 == null) {
            str5 = str4;
            arrayList = arrayListA0;
            str6 = "getAbsolutePath(...)";
            n0Var = null;
        } else {
            String str16 = serverProcess.f18728a.f35954a;
            String absolutePath3 = fileE.getAbsolutePath();
            str6 = "getAbsolutePath(...)";
            kotlin.jvm.internal.m.e(absolutePath3, str6);
            str5 = str4;
            arrayList = arrayListA0;
            n0Var = new df.n0(str16, absolutePath3, wf.m.h0(p1VarE.f20107a.size(), wf.l.U(strArrD)), arrayList, wf.l.U(strArrE), serverProcess.f18730b, str5);
        }
        serverProcess.P = n0Var;
        serverProcess.Q = false;
        if (!serverProcess.M || str5 == null || arrayList == null) {
            n0Var2 = null;
        } else {
            String str17 = serverProcess.f18728a.f35954a;
            String absolutePath4 = fileE.getAbsolutePath();
            kotlin.jvm.internal.m.e(absolutePath4, str6);
            n0Var2 = new df.n0(str17, absolutePath4, wf.m.h0(p1Var2.f20107a.size(), wf.l.U(strArrD)), arrayList, wf.l.U(strArrE), serverProcess.f18730b, str5);
        }
        serverProcess.R = n0Var2;
        long jA2 = df.c.a();
        NativeProcess nativeProcess2 = NativeProcess.f18789a;
        String absolutePath5 = fileE.getAbsolutePath();
        kotlin.jvm.internal.m.e(absolutePath5, str6);
        String absolutePath6 = serverProcess.f18730b.getAbsolutePath();
        kotlin.jvm.internal.m.e(absolutePath6, str6);
        int[] iArrNativeForkExec2 = nativeProcess2.nativeForkExec(absolutePath5, strArrD, strArrE, absolutePath6, false);
        if (iArrNativeForkExec2 == null) {
            throw new IllegalStateException("Process launch failed");
        }
        serverProcess.u0("Launch mode: " + p1Var2.f20108b + ", Java " + wVar.f5133a + '.');
        String group2 = df.c.b(Integer.valueOf(iArrNativeForkExec2[0]));
        if (jA2 <= 0) {
            kotlin.jvm.internal.m.f(group2, "group");
            if (df.c.f19777a.contains(group2)) {
                serverProcess.u0("CPU group of the server: " + group2 + " (waited " + jA2 + " ms).");
            }
        } else {
            serverProcess.u0("CPU group of the server: " + group2 + " (waited " + jA2 + " ms).");
        }
        return iArrNativeForkExec2;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [cg.i, kg.f] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4174a) {
            case 0:
                return new kk((String) this.f4177d, (qk) this.f4176c, (String) this.G, cVar);
            case 1:
                return new kk((qk) this.F, (xe.g) this.G, cVar);
            case 2:
                kk kkVar = new kk((ServerProcess) this.f4176c, cVar);
                kkVar.D = obj;
                return kkVar;
            default:
                kk kkVar2 = new kk(cVar, (kg.a) this.f4177d, (cg.i) this.G, (xg.h) this.f4176c, (xg.g[]) this.F);
                kkVar2.D = obj;
                return kkVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f4174a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((kk) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027b  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:110:0x0318  */
    /* JADX WARN: Code duplicated, block: B:147:0x0434 A[Catch: all -> 0x05dc, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x043d A[Catch: all -> 0x05dc, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0481  */
    /* JADX WARN: Code duplicated, block: B:155:0x0483  */
    /* JADX WARN: Code duplicated, block: B:166:0x04be A[Catch: all -> 0x04b1, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:170:0x04cd A[Catch: all -> 0x05dc, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:175:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:177:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:179:0x04e6 A[Catch: all -> 0x04b1, TRY_ENTER, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x04f4 A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x050a  */
    /* JADX WARN: Code duplicated, block: B:186:0x050c A[Catch: all -> 0x04b1, PHI: r2 r4 r8
      0x050c: PHI (r2v39 java.lang.Object) = (r2v29 java.lang.Object), (r2v43 java.lang.Object) binds: [B:184:0x0508, B:131:0x037c] A[DONT_GENERATE, DONT_INLINE]
      0x050c: PHI (r4v11 kotlinx.coroutines.sync.Mutex) = (r4v6 kotlinx.coroutines.sync.Mutex), (r4v12 kotlinx.coroutines.sync.Mutex) binds: [B:184:0x0508, B:131:0x037c] A[DONT_GENERATE, DONT_INLINE]
      0x050c: PHI (r8v13 java.lang.String) = (r8v5 java.lang.String), (r8v0 java.lang.String) binds: [B:184:0x0508, B:131:0x037c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0512 A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0518 A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0520 A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0527 A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0544  */
    /* JADX WARN: Code duplicated, block: B:197:0x0546 A[Catch: all -> 0x04b1, PHI: r2 r4 r8
      0x0546: PHI (r2v45 java.lang.Object) = (r2v26 java.lang.Object), (r2v49 java.lang.Object) binds: [B:195:0x0542, B:128:0x0363] A[DONT_GENERATE, DONT_INLINE]
      0x0546: PHI (r4v14 kotlinx.coroutines.sync.Mutex) = (r4v6 kotlinx.coroutines.sync.Mutex), (r4v15 kotlinx.coroutines.sync.Mutex) binds: [B:195:0x0542, B:128:0x0363] A[DONT_GENERATE, DONT_INLINE]
      0x0546: PHI (r8v15 java.lang.String) = (r8v5 java.lang.String), (r8v0 java.lang.String) binds: [B:195:0x0542, B:128:0x0363] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0549 A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0551 A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0559 A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x055f A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0575  */
    /* JADX WARN: Code duplicated, block: B:207:0x0577 A[Catch: all -> 0x04b1, PHI: r2 r4 r8
      0x0577: PHI (r2v34 java.lang.Object) = (r2v20 java.lang.Object), (r2v38 java.lang.Object) binds: [B:205:0x0573, B:134:0x0395] A[DONT_GENERATE, DONT_INLINE]
      0x0577: PHI (r4v9 kotlinx.coroutines.sync.Mutex) = (r4v6 kotlinx.coroutines.sync.Mutex), (r4v10 kotlinx.coroutines.sync.Mutex) binds: [B:205:0x0573, B:134:0x0395] A[DONT_GENERATE, DONT_INLINE]
      0x0577: PHI (r8v12 java.lang.String) = (r8v5 java.lang.String), (r8v0 java.lang.String) binds: [B:205:0x0573, B:134:0x0395] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x057a A[Catch: all -> 0x04b1, TryCatch #1 {all -> 0x04b1, blocks: (B:197:0x0546, B:186:0x050c, B:207:0x0577, B:159:0x04a5, B:166:0x04be, B:179:0x04e6, B:181:0x04ee, B:183:0x04f4, B:188:0x0512, B:189:0x0517, B:190:0x0518, B:192:0x0520, B:194:0x0527, B:198:0x0549, B:199:0x0550, B:200:0x0551, B:202:0x0559, B:204:0x055f, B:208:0x057a, B:209:0x057f), top: B:247:0x04a5 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x0580  */
    /* JADX WARN: Code duplicated, block: B:213:0x0589 A[Catch: all -> 0x05dc, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0590 A[Catch: all -> 0x05dc, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0596 A[Catch: all -> 0x05dc, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x059d A[Catch: all -> 0x05dc, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x05bf A[Catch: all -> 0x05dc, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x05d6 A[Catch: all -> 0x05dc, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:232:0x05f7 A[Catch: all -> 0x05dc, PHI: r2 r4
      0x05f7: PHI (r2v50 java.lang.Object) = (r2v17 java.lang.Object), (r2v54 java.lang.Object) binds: [B:230:0x05f4, B:123:0x0346] A[DONT_GENERATE, DONT_INLINE]
      0x05f7: PHI (r4v17 kotlinx.coroutines.sync.Mutex) = (r4v6 kotlinx.coroutines.sync.Mutex), (r4v18 kotlinx.coroutines.sync.Mutex) binds: [B:230:0x05f4, B:123:0x0346] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x060a A[Catch: all -> 0x05dc, TryCatch #8 {all -> 0x05dc, blocks: (B:232:0x05f7, B:156:0x0488, B:157:0x049f, B:164:0x04b6, B:170:0x04cd, B:211:0x0581, B:213:0x0589, B:215:0x0590, B:217:0x0596, B:219:0x059d, B:221:0x05b3, B:223:0x05bf, B:225:0x05d6, B:229:0x05e0, B:237:0x0602, B:238:0x0609, B:239:0x060a, B:240:0x0611, B:241:0x0612, B:242:0x0619, B:145:0x0401, B:147:0x0434, B:152:0x046c, B:148:0x043d, B:149:0x0443, B:151:0x045c), top: B:259:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x061a A[LOOP:6: B:149:0x0443->B:243:0x061a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x04a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0602 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x05d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x045c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5 A[LOOP:0: B:27:0x00c4->B:35:0x00e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:43:0x010a  */
    /* JADX WARN: Code duplicated, block: B:90:0x021c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0224 A[Catch: all -> 0x0247, TryCatch #5 {all -> 0x0247, blocks: (B:101:0x027e, B:88:0x0212, B:91:0x0224, B:92:0x0235, B:94:0x023b, B:97:0x024b, B:84:0x01f6), top: B:254:0x01f6 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x023b A[Catch: all -> 0x0247, LOOP:2: B:92:0x0235->B:94:0x023b, LOOP_END, TryCatch #5 {all -> 0x0247, blocks: (B:101:0x027e, B:88:0x0212, B:91:0x0224, B:92:0x0235, B:94:0x023b, B:97:0x024b, B:84:0x01f6), top: B:254:0x01f6 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0279  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v55, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v79, types: [cg.i, kg.f] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0105 -> B:42:0x0108). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0120 -> B:42:0x0108). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r59) {
        /*
            Method dump skipped, instruction units count: 1602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.kk.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(qk qkVar, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.F = qkVar;
        this.G = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(ServerProcess serverProcess, ag.c cVar) {
        super(2, cVar);
        this.f4176c = serverProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(String str, qk qkVar, String str2, ag.c cVar) {
        super(2, cVar);
        this.f4177d = str;
        this.f4176c = qkVar;
        this.G = str2;
    }
}
