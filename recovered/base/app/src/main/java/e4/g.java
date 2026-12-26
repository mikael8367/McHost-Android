package e4;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import cf.jg;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final String[] C;
    public static final int[] D;
    public static final byte[] E;
    public static final d F;
    public static final d[][] G;
    public static final d[] H;
    public static final HashMap[] I;
    public static final HashMap[] J;
    public static final HashSet K;
    public static final HashMap L;
    public static final Charset M;
    public static final byte[] N;
    public static final byte[] O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileDescriptor f20653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap[] f20655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f20656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteOrder f20657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f20661i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f20637k = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final List f20638l = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final List f20639m = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f20640n = {8, 8, 8};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f20641o = {8};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte[] f20642p = {-1, -40, -1};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final byte[] f20643q = {102, 116, 121, 112};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f20644r = {109, 105, 102, 49};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f20645s = {104, 101, 105, 99};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f20646t = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte[] f20647u = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f20648v = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte[] f20649w = {101, 88, 73, 102};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f20650x = {73, 72, 68, 82};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f20651y = {73, 69, 78, 68};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f20652z = {82, 73, 70, 70};
    public static final byte[] A = {87, 69, 66, 80};
    public static final byte[] B = {69, 88, 73, 70};

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        C = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        D = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        E = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d(256, 3, 4, "ImageWidth"), new d(257, 3, 4, "ImageLength"), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d(273, 3, 4, "StripOffsets"), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d(40962, 3, 4, "PixelXDimension"), new d(40963, 3, 4, "PixelYDimension"), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d(2, 5, 10, "GPSLatitude"), new d("GPSLongitudeRef", 3, 2), new d(4, 5, 10, "GPSLongitude"), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d(256, 3, 4, "ThumbnailImageWidth"), new d(257, 3, 4, "ThumbnailImageLength"), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d(273, 3, 4, "StripOffsets"), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        F = new d("StripOffsets", 273, 3);
        G = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        H = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        I = new HashMap[10];
        J = new HashMap[10];
        K = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        L = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        M = charsetForName;
        N = "Exif\u0000\u0000".getBytes(charsetForName);
        O = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i4 = 0;
        while (true) {
            d[][] dVarArr6 = G;
            if (i4 >= dVarArr6.length) {
                HashMap map = L;
                d[] dVarArr7 = H;
                map.put(Integer.valueOf(dVarArr7[0].f20631a), 5);
                map.put(Integer.valueOf(dVarArr7[1].f20631a), 1);
                map.put(Integer.valueOf(dVarArr7[2].f20631a), 2);
                map.put(Integer.valueOf(dVarArr7[3].f20631a), 3);
                map.put(Integer.valueOf(dVarArr7[4].f20631a), 7);
                map.put(Integer.valueOf(dVarArr7[5].f20631a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            I[i4] = new HashMap();
            J[i4] = new HashMap();
            for (d dVar : dVarArr6[i4]) {
                I[i4].put(Integer.valueOf(dVar.f20631a), dVar);
                J[i4].put(dVar.f20632b, dVar);
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a8 A[Catch: all -> 0x002e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x002e, blocks: (B:3:0x001f, B:5:0x0022, B:12:0x0037, B:18:0x0054, B:20:0x005f, B:28:0x0075, B:23:0x0066, B:26:0x006e, B:27:0x0072, B:29:0x007f, B:31:0x0088, B:33:0x008e, B:35:0x0094, B:37:0x009a, B:42:0x00a8), top: B:52:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public g(g6.i iVar) {
        d[][] dVarArr = G;
        this.f20655c = new HashMap[dVarArr.length];
        this.f20656d = new HashSet(dVarArr.length);
        this.f20657e = ByteOrder.BIG_ENDIAN;
        boolean z2 = f20637k;
        this.f20653a = null;
        for (int i4 = 0; i4 < dVarArr.length; i4++) {
            try {
                try {
                    this.f20655c[i4] = new HashMap();
                } catch (Throwable th2) {
                    a();
                    if (z2) {
                        p();
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                e = e10;
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z2) {
                    return;
                }
            } catch (UnsupportedOperationException e11) {
                e = e11;
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z2) {
                    return;
                }
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(iVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
        int iF = f(bufferedInputStream);
        this.f20654b = iF;
        if (iF == 4 || iF == 9 || iF == 13 || iF == 14) {
            b bVar = new b(bufferedInputStream);
            int i10 = this.f20654b;
            if (i10 == 4) {
                e(bVar, 0, 0);
            } else if (i10 == 13) {
                h(bVar);
            } else if (i10 == 9) {
                i(bVar);
            } else if (i10 == 14) {
                l(bVar);
            }
        } else {
            f fVar = new f(bufferedInputStream);
            int i11 = this.f20654b;
            if (i11 == 12) {
                d(fVar);
            } else if (i11 == 7) {
                g(fVar);
            } else if (i11 == 10) {
                k(fVar);
            } else {
                j(fVar);
            }
            fVar.I(this.f20659g);
            u(fVar);
        }
        a();
        if (!z2) {
            return;
        }
        p();
    }

    public static ByteOrder q(b bVar) throws IOException {
        short s3 = bVar.readShort();
        boolean z2 = f20637k;
        if (s3 == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s3 == 19789) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s3));
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.f20655c;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(M);
            map.put("DateTime", new c(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", c.a(0L, this.f20657e));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", c.a(0L, this.f20657e));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", c.a(0L, this.f20657e));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", c.a(0L, this.f20657e));
        }
    }

    public final String b(String str) {
        c cVarC = c(str);
        if (cVarC != null) {
            int i4 = cVarC.f20627a;
            if (!K.contains(str)) {
                return cVarC.f(this.f20657e);
            }
            if (str.equals("GPSTimeStamp")) {
                if (i4 != 5 && i4 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i4);
                    return null;
                }
                e[] eVarArr = (e[]) cVarC.g(this.f20657e);
                if (eVarArr == null || eVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                e eVar = eVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (eVar.f20635a / eVar.f20636b));
                e eVar2 = eVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (eVar2.f20635a / eVar2.f20636b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f20635a / eVar3.f20636b)));
            }
            try {
                return Double.toString(cVarC.d(this.f20657e));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final c c(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (f20637k) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i4 = 0; i4 < G.length; i4++) {
            c cVar = (c) this.f20655c[i4].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public final void d(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i4;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                i.a(mediaMetadataRetriever, new a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f20655c;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", c.c(Integer.parseInt(strExtractMetadata), this.f20657e));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", c.c(Integer.parseInt(strExtractMetadata2), this.f20657e));
                }
                if (strExtractMetadata3 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata3);
                    if (i10 == 90) {
                        i4 = 6;
                    } else if (i10 != 180) {
                        i4 = i10 != 270 ? 1 : 8;
                    } else {
                        i4 = 3;
                    }
                    mapArr[0].put("Orientation", c.c(i4, this.f20657e));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata4);
                    int i12 = Integer.parseInt(strExtractMetadata5);
                    if (i12 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.I(i11);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i13 = i11 + 6;
                    int i14 = i12 - 6;
                    if (!Arrays.equals(bArr, N)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i14];
                    fVar.readFully(bArr2);
                    this.f20659g = i13;
                    r(0, bArr2);
                }
                if (f20637k) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th2) {
            mediaMetadataRetriever.release();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b A[LOOP:2: B:65:0x0131->B:70:0x013b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x014d  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x017f A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(e4.b r23, int r24, int r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.g.e(e4.b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:109:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x0142  */
    /* JADX WARN: Code duplicated, block: B:114:0x0149  */
    /* JADX WARN: Code duplicated, block: B:117:0x0152 A[LOOP:2: B:112:0x0144->B:117:0x0152, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0158 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x015b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0162  */
    /* JADX WARN: Code duplicated, block: B:128:0x016b A[LOOP:3: B:123:0x015d->B:128:0x016b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0175  */
    /* JADX WARN: Code duplicated, block: B:135:0x017f A[LOOP:4: B:130:0x0170->B:135:0x017f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:139:0x0187 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:156:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0168 A[EDGE_INSN: B:173:0x0168->B:127:0x0168 BREAK  A[LOOP:3: B:123:0x015d->B:128:0x016b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0182 A[EDGE_INSN: B:174:0x0182->B:136:0x0182 BREAK  A[LOOP:4: B:130:0x0170->B:135:0x017f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0168 A[EDGE_INSN: B:175:0x0168->B:127:0x0168 BREAK  A[LOOP:3: B:123:0x015d->B:128:0x016b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x0107 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x011e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    public final int f(BufferedInputStream bufferedInputStream) throws Throwable {
        b bVar;
        int i4;
        b bVar2;
        b bVar3;
        b bVar4;
        int i10;
        b bVar5;
        b bVar6;
        int i11;
        int i12;
        byte[] bArr;
        int i13;
        int i14;
        byte[] bArr2;
        int i15;
        byte[] bArr3;
        b bVar7;
        short s3;
        long j;
        bufferedInputStream.mark(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
        byte[] bArr4 = new byte[UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i16 = 0;
        while (true) {
            byte[] bArr5 = f20642p;
            if (i16 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i16] != bArr5[i16]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i17 = 0; i17 < bytes.length; i17++) {
                    if (bArr4[i17] != bytes[i17]) {
                        int i18 = 1;
                        try {
                            try {
                                try {
                                    bVar2 = new b(bArr4);
                                    try {
                                        try {
                                            long j10 = bVar2.readInt();
                                            byte[] bArr6 = new byte[4];
                                            bVar2.readFully(bArr6);
                                            if (Arrays.equals(bArr6, f20643q)) {
                                                if (j10 == 1) {
                                                    j10 = bVar2.readLong();
                                                    j = 16;
                                                    if (j10 < 16) {
                                                    }
                                                    bVar4 = new b(bArr4);
                                                    ByteOrder byteOrderQ = q(bVar4);
                                                    this.f20657e = byteOrderQ;
                                                    bVar4.f20624c = byteOrderQ;
                                                    s3 = bVar4.readShort();
                                                    if (s3 != 20306 || s3 == 21330) {
                                                        i10 = 1;
                                                    } else {
                                                        i10 = i4;
                                                    }
                                                    bVar4.close();
                                                    if (i10 != 0) {
                                                        return 7;
                                                    }
                                                    try {
                                                        bVar7 = new b(bArr4);
                                                        try {
                                                            ByteOrder byteOrderQ2 = q(bVar7);
                                                            this.f20657e = byteOrderQ2;
                                                            bVar7.f20624c = byteOrderQ2;
                                                            if (bVar7.readShort() == 85) {
                                                                i11 = 1;
                                                            } else {
                                                                i11 = i4;
                                                            }
                                                            bVar7.close();
                                                        } catch (Exception unused) {
                                                            bVar6 = bVar7;
                                                            if (bVar6 != null) {
                                                                bVar6.close();
                                                            }
                                                            i11 = i4;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            bVar5 = bVar7;
                                                            if (bVar5 != null) {
                                                                bVar5.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception unused2) {
                                                        bVar6 = null;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        bVar5 = null;
                                                    }
                                                    if (i11 != 0) {
                                                        return 10;
                                                    }
                                                    i12 = i4;
                                                    while (true) {
                                                        bArr = f20648v;
                                                        if (i12 < bArr.length) {
                                                            i13 = 1;
                                                            break;
                                                        }
                                                        if (bArr4[i12] != bArr[i12]) {
                                                            i13 = i4;
                                                            break;
                                                        }
                                                        i12++;
                                                    }
                                                    if (i13 != 0) {
                                                        return 13;
                                                    }
                                                    i14 = i4;
                                                    while (true) {
                                                        bArr2 = f20652z;
                                                        if (i14 < bArr2.length) {
                                                            i15 = i4;
                                                            while (true) {
                                                                bArr3 = A;
                                                                if (i15 >= bArr3.length) {
                                                                    break;
                                                                }
                                                                if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                                                    break;
                                                                }
                                                                i15++;
                                                            }
                                                            if (i18 != 0) {
                                                                return 14;
                                                            }
                                                            return i4;
                                                        }
                                                        if (bArr4[i14] != bArr2[i14]) {
                                                            break;
                                                        }
                                                        i14++;
                                                    }
                                                    i18 = i4;
                                                    if (i18 != 0) {
                                                        return 14;
                                                    }
                                                    return i4;
                                                }
                                                j = 8;
                                                i4 = 0;
                                                long j11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION;
                                                if (j10 > j11) {
                                                    j10 = j11;
                                                }
                                                long j12 = j10 - j;
                                                if (j12 >= 8) {
                                                    try {
                                                        byte[] bArr7 = new byte[4];
                                                        boolean z2 = false;
                                                        boolean z8 = false;
                                                        for (long j13 = 0; j13 < j12 / 4; j13++) {
                                                            try {
                                                                bVar2.readFully(bArr7);
                                                                if (j13 != 1) {
                                                                    if (Arrays.equals(bArr7, f20644r)) {
                                                                        z2 = true;
                                                                    } else if (Arrays.equals(bArr7, f20645s)) {
                                                                        z8 = true;
                                                                    }
                                                                    if (z2 && z8) {
                                                                        bVar2.close();
                                                                        return 12;
                                                                    }
                                                                }
                                                            } catch (EOFException unused3) {
                                                            }
                                                        }
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        if (f20637k) {
                                                            Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                        }
                                                        if (bVar2 != null) {
                                                        }
                                                        bVar4 = new b(bArr4);
                                                        ByteOrder byteOrderQ3 = q(bVar4);
                                                        this.f20657e = byteOrderQ3;
                                                        bVar4.f20624c = byteOrderQ3;
                                                        s3 = bVar4.readShort();
                                                        if (s3 != 20306) {
                                                            i10 = 1;
                                                        } else {
                                                            i10 = 1;
                                                        }
                                                        bVar4.close();
                                                        if (i10 != 0) {
                                                            return 7;
                                                        }
                                                        bVar7 = new b(bArr4);
                                                        ByteOrder byteOrderQ4 = q(bVar7);
                                                        this.f20657e = byteOrderQ4;
                                                        bVar7.f20624c = byteOrderQ4;
                                                        if (bVar7.readShort() == 85) {
                                                            i11 = 1;
                                                        } else {
                                                            i11 = i4;
                                                        }
                                                        bVar7.close();
                                                        if (i11 != 0) {
                                                            return 10;
                                                        }
                                                        i12 = i4;
                                                        while (true) {
                                                            bArr = f20648v;
                                                            if (i12 < bArr.length) {
                                                                i13 = 1;
                                                                break;
                                                            }
                                                            if (bArr4[i12] != bArr[i12]) {
                                                                i13 = i4;
                                                                break;
                                                            }
                                                            i12++;
                                                        }
                                                        if (i13 != 0) {
                                                            return 13;
                                                        }
                                                        i14 = i4;
                                                        while (true) {
                                                            bArr2 = f20652z;
                                                            if (i14 < bArr2.length) {
                                                                i15 = i4;
                                                                while (true) {
                                                                    bArr3 = A;
                                                                    if (i15 >= bArr3.length) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i15++;
                                                                }
                                                                if (i18 != 0) {
                                                                    return 14;
                                                                }
                                                                return i4;
                                                            }
                                                            if (bArr4[i14] != bArr2[i14]) {
                                                                break;
                                                                break;
                                                            }
                                                            i14++;
                                                        }
                                                        i18 = i4;
                                                        if (i18 != 0) {
                                                            return 14;
                                                        }
                                                        return i4;
                                                    }
                                                }
                                                bVar2.close();
                                                bVar4 = new b(bArr4);
                                                ByteOrder byteOrderQ5 = q(bVar4);
                                                this.f20657e = byteOrderQ5;
                                                bVar4.f20624c = byteOrderQ5;
                                                s3 = bVar4.readShort();
                                                if (s3 != 20306) {
                                                    i10 = 1;
                                                } else {
                                                    i10 = 1;
                                                }
                                                bVar4.close();
                                                if (i10 != 0) {
                                                    return 7;
                                                }
                                                bVar7 = new b(bArr4);
                                                ByteOrder byteOrderQ6 = q(bVar7);
                                                this.f20657e = byteOrderQ6;
                                                bVar7.f20624c = byteOrderQ6;
                                                if (bVar7.readShort() == 85) {
                                                    i11 = 1;
                                                } else {
                                                    i11 = i4;
                                                }
                                                bVar7.close();
                                                if (i11 != 0) {
                                                    return 10;
                                                }
                                                i12 = i4;
                                                while (true) {
                                                    bArr = f20648v;
                                                    if (i12 < bArr.length) {
                                                        i13 = 1;
                                                        break;
                                                    }
                                                    if (bArr4[i12] != bArr[i12]) {
                                                        i13 = i4;
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (i13 != 0) {
                                                    return 13;
                                                }
                                                i14 = i4;
                                                while (true) {
                                                    bArr2 = f20652z;
                                                    if (i14 < bArr2.length) {
                                                        i15 = i4;
                                                        while (true) {
                                                            bArr3 = A;
                                                            if (i15 >= bArr3.length) {
                                                                break;
                                                                break;
                                                            }
                                                            if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                                                break;
                                                                break;
                                                            }
                                                            i15++;
                                                        }
                                                        if (i18 != 0) {
                                                            return 14;
                                                        }
                                                        return i4;
                                                    }
                                                    if (bArr4[i14] != bArr2[i14]) {
                                                        break;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                i18 = i4;
                                                if (i18 != 0) {
                                                    return 14;
                                                }
                                                return i4;
                                            }
                                            bVar2.close();
                                            i4 = 0;
                                        } catch (Exception e11) {
                                            e = e11;
                                            i4 = 0;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        bVar = bVar2;
                                        if (bVar != null) {
                                            bVar.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    i4 = 0;
                                    bVar2 = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    bVar = null;
                                }
                                ByteOrder byteOrderQ7 = q(bVar4);
                                this.f20657e = byteOrderQ7;
                                bVar4.f20624c = byteOrderQ7;
                                s3 = bVar4.readShort();
                                if (s3 != 20306) {
                                    i10 = 1;
                                } else {
                                    i10 = 1;
                                }
                                bVar4.close();
                            } catch (Exception unused4) {
                                if (bVar4 != null) {
                                    bVar4.close();
                                }
                                i10 = i4;
                            } catch (Throwable th6) {
                                th = th6;
                                bVar3 = bVar4;
                                if (bVar3 != null) {
                                    bVar3.close();
                                }
                                throw th;
                            }
                            bVar4 = new b(bArr4);
                        } catch (Exception unused5) {
                            bVar4 = null;
                        } catch (Throwable th7) {
                            th = th7;
                            bVar3 = null;
                        }
                        if (i10 != 0) {
                            return 7;
                        }
                        bVar7 = new b(bArr4);
                        ByteOrder byteOrderQ8 = q(bVar7);
                        this.f20657e = byteOrderQ8;
                        bVar7.f20624c = byteOrderQ8;
                        if (bVar7.readShort() == 85) {
                            i11 = 1;
                        } else {
                            i11 = i4;
                        }
                        bVar7.close();
                        if (i11 != 0) {
                            return 10;
                        }
                        i12 = i4;
                        while (true) {
                            bArr = f20648v;
                            if (i12 < bArr.length) {
                                i13 = 1;
                                break;
                            }
                            if (bArr4[i12] != bArr[i12]) {
                                i13 = i4;
                                break;
                            }
                            i12++;
                        }
                        if (i13 != 0) {
                            return 13;
                        }
                        i14 = i4;
                        while (true) {
                            bArr2 = f20652z;
                            if (i14 < bArr2.length) {
                                i15 = i4;
                                while (true) {
                                    bArr3 = A;
                                    if (i15 >= bArr3.length) {
                                        break;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                        break;
                                        break;
                                    }
                                    i15++;
                                }
                                if (i18 != 0) {
                                    return 14;
                                }
                                return i4;
                            }
                            if (bArr4[i14] != bArr2[i14]) {
                                break;
                                break;
                            }
                            i14++;
                        }
                        i18 = i4;
                        if (i18 != 0) {
                            return 14;
                        }
                        return i4;
                    }
                }
                return 9;
            }
            i16++;
        }
    }

    public final void g(f fVar) throws IOException {
        int i4;
        int i10;
        j(fVar);
        HashMap[] mapArr = this.f20655c;
        c cVar = (c) mapArr[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f20630d);
            fVar2.f20624c = this.f20657e;
            byte[] bArr = f20646t;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.I(0L);
            byte[] bArr3 = f20647u;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.I(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.I(12L);
            }
            s(fVar2, 6);
            c cVar2 = (c) mapArr[7].get("PreviewImageStart");
            c cVar3 = (c) mapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", cVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) mapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.g(this.f20657e);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i11 = iArr[2];
                int i12 = iArr[0];
                if (i11 <= i12 || (i4 = iArr[3]) <= (i10 = iArr[1])) {
                    return;
                }
                int i13 = (i11 - i12) + 1;
                int i14 = (i4 - i10) + 1;
                if (i13 < i14) {
                    int i15 = i13 + i14;
                    i14 = i15 - i14;
                    i13 = i15 - i14;
                }
                c cVarC = c.c(i13, this.f20657e);
                c cVarC2 = c.c(i14, this.f20657e);
                mapArr[0].put("ImageWidth", cVarC);
                mapArr[0].put("ImageLength", cVarC2);
            }
        }
    }

    public final void h(b bVar) throws IOException {
        if (f20637k) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f20624c = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f20648v;
        bVar.k(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i4 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i10 = length + 8;
                if (i10 == 16 && !Arrays.equals(bArr2, f20650x)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f20651y)) {
                    return;
                }
                if (Arrays.equals(bArr2, f20649w)) {
                    byte[] bArr3 = new byte[i4];
                    bVar.readFully(bArr3);
                    int i11 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i11) {
                        this.f20659g = i10;
                        r(0, bArr3);
                        x();
                        u(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i11 + ", calculated CRC value: " + crc32.getValue());
                }
                int i12 = i4 + 4;
                bVar.k(i12);
                length = i10 + i12;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void i(b bVar) throws IOException {
        boolean z2 = f20637k;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.k(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i4 = ByteBuffer.wrap(bArr).getInt();
        int i10 = ByteBuffer.wrap(bArr2).getInt();
        int i11 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i10];
        bVar.k(i4 - bVar.f20623b);
        bVar.readFully(bArr4);
        e(new b(bArr4), i4, 5);
        bVar.k(i11 - bVar.f20623b);
        bVar.f20624c = ByteOrder.BIG_ENDIAN;
        int i12 = bVar.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i12);
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == F.f20631a) {
                short s3 = bVar.readShort();
                short s10 = bVar.readShort();
                c cVarC = c.c(s3, this.f20657e);
                c cVarC2 = c.c(s10, this.f20657e);
                HashMap[] mapArr = this.f20655c;
                mapArr[0].put("ImageLength", cVarC);
                mapArr[0].put("ImageWidth", cVarC2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s3) + ", width: " + ((int) s10));
                    return;
                }
                return;
            }
            bVar.k(unsignedShort2);
        }
    }

    public final void j(f fVar) throws IOException {
        o(fVar);
        s(fVar, 0);
        w(fVar, 0);
        w(fVar, 5);
        w(fVar, 4);
        x();
        if (this.f20654b == 8) {
            HashMap[] mapArr = this.f20655c;
            c cVar = (c) mapArr[1].get("MakerNote");
            if (cVar != null) {
                f fVar2 = new f(cVar.f20630d);
                fVar2.f20624c = this.f20657e;
                fVar2.k(6);
                s(fVar2, 9);
                c cVar2 = (c) mapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    mapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final void k(f fVar) throws IOException {
        if (f20637k) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        j(fVar);
        HashMap[] mapArr = this.f20655c;
        c cVar = (c) mapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            e(new b(cVar.f20630d), (int) cVar.f20629c, 5);
        }
        c cVar2 = (c) mapArr[0].get("ISO");
        c cVar3 = (c) mapArr[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cVar2);
    }

    public final void l(b bVar) throws IOException {
        if (f20637k) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f20624c = ByteOrder.LITTLE_ENDIAN;
        bVar.k(f20652z.length);
        int i4 = bVar.readInt() + 8;
        byte[] bArr = A;
        bVar.k(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i10 = bVar.readInt();
                int i11 = length + 8;
                if (Arrays.equals(B, bArr2)) {
                    byte[] bArr3 = new byte[i10];
                    bVar.readFully(bArr3);
                    this.f20659g = i11;
                    r(0, bArr3);
                    u(new b(bArr3));
                    return;
                }
                if (i10 % 2 == 1) {
                    i10++;
                }
                length = i11 + i10;
                if (length == i4) {
                    return;
                }
                if (length > i4) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.k(i10);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void m(b bVar, HashMap map) throws IOException {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iE = cVar.e(this.f20657e);
        int iE2 = cVar2.e(this.f20657e);
        if (this.f20654b == 7) {
            iE += this.f20660h;
        }
        if (iE > 0 && iE2 > 0 && this.f20653a == null) {
            bVar.k(iE);
            bVar.readFully(new byte[iE2]);
        }
        if (f20637k) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iE + ", length: " + iE2);
        }
    }

    public final boolean n(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.e(this.f20657e) <= 512 && cVar2.e(this.f20657e) <= 512;
    }

    public final void o(f fVar) throws IOException {
        ByteOrder byteOrderQ = q(fVar);
        this.f20657e = byteOrderQ;
        fVar.f20624c = byteOrderQ;
        int unsignedShort = fVar.readUnsignedShort();
        int i4 = this.f20654b;
        if (i4 != 7 && i4 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i10 = fVar.readInt();
        if (i10 < 8) {
            throw new IOException(l.c.e(i10, "Invalid first Ifd offset: "));
        }
        int i11 = i10 - 8;
        if (i11 > 0) {
            fVar.k(i11);
        }
    }

    public final void p() {
        int i4 = 0;
        while (true) {
            HashMap[] mapArr = this.f20655c;
            if (i4 >= mapArr.length) {
                return;
            }
            StringBuilder sbD = x8.b.d("The size of tag group[", i4, "]: ");
            sbD.append(mapArr[i4].size());
            Log.d("ExifInterface", sbD.toString());
            for (Map.Entry entry : mapArr[i4].entrySet()) {
                c cVar = (c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + cVar.toString() + ", tagValue: '" + cVar.f(this.f20657e) + "'");
            }
            i4++;
        }
    }

    public final void r(int i4, byte[] bArr) throws IOException {
        f fVar = new f(bArr);
        o(fVar);
        s(fVar, i4);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0214  */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:139:0x0301  */
    /* JADX WARN: Code duplicated, block: B:148:0x032b  */
    /* JADX WARN: Code duplicated, block: B:175:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    /* JADX WARN: Code duplicated, block: B:99:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0166, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01eb, please report this as an issue */
    public final void s(f fVar, int i4) throws IOException {
        HashMap[] mapArr;
        long j;
        long j10;
        boolean z2;
        int i10;
        long j11;
        Integer num;
        HashSet hashSet;
        long j12;
        String str;
        int unsignedShort;
        long j13;
        String strJ;
        int i11;
        int i12 = fVar.f20623b;
        int i13 = fVar.f20626e;
        Integer numValueOf = Integer.valueOf(i12);
        HashSet hashSet2 = this.f20656d;
        hashSet2.add(numValueOf);
        short s3 = fVar.readShort();
        boolean z8 = f20637k;
        if (z8) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s3));
        }
        if (s3 <= 0) {
            return;
        }
        short s10 = 0;
        while (true) {
            mapArr = this.f20655c;
            if (s10 >= s3) {
                break;
            }
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i14 = fVar.readInt();
            long j14 = ((long) fVar.f20623b) + 4;
            short s11 = s3;
            d dVar = (d) I[i4].get(Integer.valueOf(unsignedShort2));
            if (z8) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i4), Integer.valueOf(unsignedShort2), dVar != null ? dVar.f20632b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i14)));
            }
            if (dVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = D;
                    if (unsignedShort3 < iArr.length) {
                        int i15 = dVar.f20633c;
                        if (i15 == 7 || unsignedShort3 == 7 || i15 == unsignedShort3 || (i10 = dVar.f20634d) == unsignedShort3 || (((i15 == 4 || i10 == 4) && unsignedShort3 == 3) || (((i15 == 9 || i10 == 9) && unsignedShort3 == 8) || ((i15 == 12 || i10 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i15;
                            }
                            j = j14;
                            j10 = ((long) i14) * ((long) iArr[unsignedShort3]);
                            if (j10 < 0 || j10 > 2147483647L) {
                                if (z8 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i14);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z8 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + C[unsignedShort3] + ") is unexpected for tag: " + dVar.f20632b);
                        }
                    }
                    if (z2) {
                        j11 = j;
                        if (j10 > 4) {
                            i11 = fVar.readInt();
                            if (z8 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i11);
                            }
                            if (this.f20654b == 7) {
                                if ("MakerNote".equals(dVar.f20632b)) {
                                    this.f20660h = i11;
                                } else if (i4 != 6 && "ThumbnailImage".equals(dVar.f20632b)) {
                                    this.f20661i = i11;
                                    this.j = i14;
                                    c cVarC = c.c(6, this.f20657e);
                                    c cVarA = c.a(this.f20661i, this.f20657e);
                                    c cVarA2 = c.a(this.j, this.f20657e);
                                    mapArr[4].put("Compression", cVarC);
                                    mapArr[4].put("JPEGInterchangeFormat", cVarA);
                                    mapArr[4].put("JPEGInterchangeFormatLength", cVarA2);
                                }
                            }
                            fVar.I(i11);
                        } else {
                            j11 = j11;
                            unsignedShort2 = unsignedShort2;
                            dVar = dVar;
                        }
                        num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                        if (z8 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j13 = ((long) fVar.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = fVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = fVar.readInt();
                                } else {
                                    j13 = -1;
                                }
                                if (z8 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j13), dVar.f20632b));
                                }
                                if (j13 > 0 || (i13 != -1 && j13 >= i13)) {
                                    hashSet = hashSet2;
                                    if (z8 != 0) {
                                        strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i13 != -1) {
                                            strJ = strJ + " (total length: " + i13 + ")";
                                        }
                                        Log.d("ExifInterface", strJ);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j13))) {
                                        fVar.I(j13);
                                        s(fVar, num.intValue());
                                    } else if (z8 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j13 + ")");
                                    }
                                }
                                fVar.I(j11);
                            } else {
                                unsignedShort = fVar.readUnsignedShort();
                            }
                            j13 = unsignedShort;
                            if (z8 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j13), dVar.f20632b));
                            }
                            if (j13 > 0) {
                                hashSet = hashSet2;
                                if (z8 != 0) {
                                    strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i13 != -1) {
                                        strJ = strJ + " (total length: " + i13 + ")";
                                    }
                                    Log.d("ExifInterface", strJ);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z8 != 0) {
                                    strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i13 != -1) {
                                        strJ = strJ + " (total length: " + i13 + ")";
                                    }
                                    Log.d("ExifInterface", strJ);
                                }
                            }
                            fVar.I(j11);
                        } else {
                            hashSet = hashSet2;
                            j12 = j11;
                            int i16 = fVar.f20623b + this.f20659g;
                            byte[] bArr = new byte[(int) j10];
                            fVar.readFully(bArr);
                            c cVar = new c(i16, bArr, unsignedShort3, i14);
                            HashMap map = mapArr[i4];
                            str = dVar.f20632b;
                            map.put(str, cVar);
                            if ("DNGVersion".equals(str)) {
                                this.f20654b = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && cVar.f(this.f20657e).contains("PENTAX")) || ("Compression".equals(str) && cVar.e(this.f20657e) == 65535)) {
                                this.f20654b = 8;
                            }
                            if (fVar.f20623b != j12) {
                                fVar.I(j12);
                            }
                        }
                    } else {
                        fVar.I(j);
                        hashSet = hashSet2;
                    }
                    s10 = (short) (s10 + 1);
                    hashSet2 = hashSet;
                    s3 = s11;
                    z8 = z8;
                }
                j = j14;
                if (z8 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j10 = 0;
                z2 = false;
                if (z2) {
                    fVar.I(j);
                    hashSet = hashSet2;
                } else {
                    j11 = j;
                    if (j10 > 4) {
                        i11 = fVar.readInt();
                        if (z8 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i11);
                        }
                        if (this.f20654b == 7) {
                            if ("MakerNote".equals(dVar.f20632b)) {
                                this.f20660h = i11;
                            } else if (i4 != 6) {
                            }
                        }
                        fVar.I(i11);
                    } else {
                        j11 = j11;
                        unsignedShort2 = unsignedShort2;
                        dVar = dVar;
                    }
                    num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                    if (z8 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j13 = ((long) fVar.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = fVar.readInt();
                            } else {
                                unsignedShort = fVar.readShort();
                            }
                            if (z8 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j13), dVar.f20632b));
                            }
                            if (j13 > 0) {
                                hashSet = hashSet2;
                                if (z8 != 0) {
                                    strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i13 != -1) {
                                        strJ = strJ + " (total length: " + i13 + ")";
                                    }
                                    Log.d("ExifInterface", strJ);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z8 != 0) {
                                    strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i13 != -1) {
                                        strJ = strJ + " (total length: " + i13 + ")";
                                    }
                                    Log.d("ExifInterface", strJ);
                                }
                            }
                            fVar.I(j11);
                        } else {
                            unsignedShort = fVar.readUnsignedShort();
                        }
                        j13 = unsignedShort;
                        if (z8 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j13), dVar.f20632b));
                        }
                        if (j13 > 0) {
                            hashSet = hashSet2;
                            if (z8 != 0) {
                                strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strJ = strJ + " (total length: " + i13 + ")";
                                }
                                Log.d("ExifInterface", strJ);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z8 != 0) {
                                strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strJ = strJ + " (total length: " + i13 + ")";
                                }
                                Log.d("ExifInterface", strJ);
                            }
                        }
                        fVar.I(j11);
                    } else {
                        hashSet = hashSet2;
                        j12 = j11;
                        int i17 = fVar.f20623b + this.f20659g;
                        byte[] bArr2 = new byte[(int) j10];
                        fVar.readFully(bArr2);
                        c cVar2 = new c(i17, bArr2, unsignedShort3, i14);
                        HashMap map2 = mapArr[i4];
                        str = dVar.f20632b;
                        map2.put(str, cVar2);
                        if ("DNGVersion".equals(str)) {
                            this.f20654b = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.f20654b = 8;
                        if (fVar.f20623b != j12) {
                            fVar.I(j12);
                        }
                    }
                }
                s10 = (short) (s10 + 1);
                hashSet2 = hashSet;
                s3 = s11;
                z8 = z8;
            } else if (z8) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j = j14;
            j10 = 0;
            z2 = false;
            if (z2) {
                fVar.I(j);
                hashSet = hashSet2;
            } else {
                j11 = j;
                if (j10 > 4) {
                    i11 = fVar.readInt();
                    if (z8 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i11);
                    }
                    if (this.f20654b == 7) {
                        if ("MakerNote".equals(dVar.f20632b)) {
                            this.f20660h = i11;
                        } else if (i4 != 6) {
                        }
                    }
                    fVar.I(i11);
                } else {
                    j11 = j11;
                    unsignedShort2 = unsignedShort2;
                    dVar = dVar;
                }
                num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                if (z8 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j13 = ((long) fVar.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = fVar.readInt();
                        } else {
                            unsignedShort = fVar.readShort();
                        }
                        if (z8 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j13), dVar.f20632b));
                        }
                        if (j13 > 0) {
                            hashSet = hashSet2;
                            if (z8 != 0) {
                                strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strJ = strJ + " (total length: " + i13 + ")";
                                }
                                Log.d("ExifInterface", strJ);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z8 != 0) {
                                strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strJ = strJ + " (total length: " + i13 + ")";
                                }
                                Log.d("ExifInterface", strJ);
                            }
                        }
                        fVar.I(j11);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    j13 = unsignedShort;
                    if (z8 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j13), dVar.f20632b));
                    }
                    if (j13 > 0) {
                        hashSet = hashSet2;
                        if (z8 != 0) {
                            strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                            if (i13 != -1) {
                                strJ = strJ + " (total length: " + i13 + ")";
                            }
                            Log.d("ExifInterface", strJ);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z8 != 0) {
                            strJ = com.google.android.recaptcha.internal.a.j(j13, "Skip jump into the IFD since its offset is invalid: ");
                            if (i13 != -1) {
                                strJ = strJ + " (total length: " + i13 + ")";
                            }
                            Log.d("ExifInterface", strJ);
                        }
                    }
                    fVar.I(j11);
                } else {
                    hashSet = hashSet2;
                    j12 = j11;
                    int i18 = fVar.f20623b + this.f20659g;
                    byte[] bArr3 = new byte[(int) j10];
                    fVar.readFully(bArr3);
                    c cVar3 = new c(i18, bArr3, unsignedShort3, i14);
                    HashMap map3 = mapArr[i4];
                    str = dVar.f20632b;
                    map3.put(str, cVar3);
                    if ("DNGVersion".equals(str)) {
                        this.f20654b = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f20654b = 8;
                    if (fVar.f20623b != j12) {
                        fVar.I(j12);
                    }
                }
            }
            s10 = (short) (s10 + 1);
            hashSet2 = hashSet;
            s3 = s11;
            z8 = z8;
        }
        HashSet hashSet3 = hashSet2;
        boolean z10 = z8;
        int i19 = fVar.readInt();
        if (z10) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i19)));
        }
        long j15 = i19;
        if (j15 <= 0) {
            if (z10) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i19);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i19))) {
            if (z10) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i19);
                return;
            }
            return;
        }
        fVar.I(j15);
        if (mapArr[4].isEmpty()) {
            s(fVar, 4);
        } else if (mapArr[5].isEmpty()) {
            s(fVar, 5);
        }
    }

    public final void t(String str, int i4, String str2) {
        HashMap[] mapArr = this.f20655c;
        if (mapArr[i4].isEmpty() || mapArr[i4].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i4];
        map.put(str2, map.get(str));
        mapArr[i4].remove(str);
    }

    public final void u(b bVar) throws IOException {
        c cVar;
        int iE;
        HashMap map = this.f20655c[4];
        c cVar2 = (c) map.get("Compression");
        if (cVar2 == null) {
            m(bVar, map);
            return;
        }
        int iE2 = cVar2.e(this.f20657e);
        if (iE2 != 1) {
            if (iE2 == 6) {
                m(bVar, map);
                return;
            } else if (iE2 != 7) {
                return;
            }
        }
        c cVar3 = (c) map.get("BitsPerSample");
        if (cVar3 != null) {
            int[] iArr = (int[]) cVar3.g(this.f20657e);
            int[] iArr2 = f20640n;
            if (Arrays.equals(iArr2, iArr) || (this.f20654b == 3 && (cVar = (c) map.get("PhotometricInterpretation")) != null && (((iE = cVar.e(this.f20657e)) == 1 && Arrays.equals(iArr, f20641o)) || (iE == 6 && Arrays.equals(iArr, iArr2))))) {
                c cVar4 = (c) map.get("StripOffsets");
                c cVar5 = (c) map.get("StripByteCounts");
                if (cVar4 == null || cVar5 == null) {
                    return;
                }
                long[] jArrJ = jg.j(cVar4.g(this.f20657e));
                long[] jArrJ2 = jg.j(cVar5.g(this.f20657e));
                if (jArrJ == null || jArrJ.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrJ2 == null || jArrJ2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrJ.length != jArrJ2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j10 : jArrJ2) {
                    j += j10;
                }
                byte[] bArr = new byte[(int) j];
                this.f20658f = true;
                int i4 = 0;
                int i10 = 0;
                for (int i11 = 0; i11 < jArrJ.length; i11++) {
                    int i12 = (int) jArrJ[i11];
                    int i13 = (int) jArrJ2[i11];
                    if (i11 < jArrJ.length - 1 && i12 + i13 != jArrJ[i11 + 1]) {
                        this.f20658f = false;
                    }
                    int i14 = i12 - i4;
                    if (i14 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        bVar.k(i14);
                        int i15 = i4 + i14;
                        byte[] bArr2 = new byte[i13];
                        try {
                            bVar.readFully(bArr2);
                            i4 = i15 + i13;
                            System.arraycopy(bArr2, 0, bArr, i10, i13);
                            i10 += i13;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i13 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i14 + " bytes.");
                        return;
                    }
                }
                if (this.f20658f) {
                    long j11 = jArrJ[0];
                    return;
                }
                return;
            }
        }
        if (f20637k) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void v(int i4, int i10) {
        HashMap[] mapArr = this.f20655c;
        boolean zIsEmpty = mapArr[i4].isEmpty();
        boolean z2 = f20637k;
        if (zIsEmpty || mapArr[i10].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = (c) mapArr[i4].get("ImageLength");
        c cVar2 = (c) mapArr[i4].get("ImageWidth");
        c cVar3 = (c) mapArr[i10].get("ImageLength");
        c cVar4 = (c) mapArr[i10].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iE = cVar.e(this.f20657e);
        int iE2 = cVar2.e(this.f20657e);
        int iE3 = cVar3.e(this.f20657e);
        int iE4 = cVar4.e(this.f20657e);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i4];
        mapArr[i4] = mapArr[i10];
        mapArr[i10] = map;
    }

    public final void w(f fVar, int i4) throws IOException {
        c cVarC;
        c cVarC2;
        HashMap[] mapArr = this.f20655c;
        c cVar = (c) mapArr[i4].get("DefaultCropSize");
        c cVar2 = (c) mapArr[i4].get("SensorTopBorder");
        c cVar3 = (c) mapArr[i4].get("SensorLeftBorder");
        c cVar4 = (c) mapArr[i4].get("SensorBottomBorder");
        c cVar5 = (c) mapArr[i4].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f20627a == 5) {
                e[] eVarArr = (e[]) cVar.g(this.f20657e);
                if (eVarArr == null || eVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                    return;
                }
                cVarC = c.b(eVarArr[0], this.f20657e);
                cVarC2 = c.b(eVarArr[1], this.f20657e);
            } else {
                int[] iArr = (int[]) cVar.g(this.f20657e);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                cVarC = c.c(iArr[0], this.f20657e);
                cVarC2 = c.c(iArr[1], this.f20657e);
            }
            mapArr[i4].put("ImageWidth", cVarC);
            mapArr[i4].put("ImageLength", cVarC2);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int iE = cVar2.e(this.f20657e);
            int iE2 = cVar4.e(this.f20657e);
            int iE3 = cVar5.e(this.f20657e);
            int iE4 = cVar3.e(this.f20657e);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            c cVarC3 = c.c(iE2 - iE, this.f20657e);
            c cVarC4 = c.c(iE3 - iE4, this.f20657e);
            mapArr[i4].put("ImageLength", cVarC3);
            mapArr[i4].put("ImageWidth", cVarC4);
            return;
        }
        c cVar6 = (c) mapArr[i4].get("ImageLength");
        c cVar7 = (c) mapArr[i4].get("ImageWidth");
        if (cVar6 == null || cVar7 == null) {
            c cVar8 = (c) mapArr[i4].get("JPEGInterchangeFormat");
            c cVar9 = (c) mapArr[i4].get("JPEGInterchangeFormatLength");
            if (cVar8 == null || cVar9 == null) {
                return;
            }
            int iE5 = cVar8.e(this.f20657e);
            int iE6 = cVar8.e(this.f20657e);
            fVar.I(iE5);
            byte[] bArr = new byte[iE6];
            fVar.readFully(bArr);
            e(new b(bArr), iE5, i4);
        }
    }

    public final void x() {
        v(0, 5);
        v(0, 4);
        v(5, 4);
        HashMap[] mapArr = this.f20655c;
        c cVar = (c) mapArr[1].get("PixelXDimension");
        c cVar2 = (c) mapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            mapArr[0].put("ImageWidth", cVar);
            mapArr[0].put("ImageLength", cVar2);
        }
        if (mapArr[4].isEmpty() && n(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!n(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        t("ThumbnailOrientation", 0, "Orientation");
        t("ThumbnailImageLength", 0, "ImageLength");
        t("ThumbnailImageWidth", 0, "ImageWidth");
        t("ThumbnailOrientation", 5, "Orientation");
        t("ThumbnailImageLength", 5, "ImageLength");
        t("ThumbnailImageWidth", 5, "ImageWidth");
        t("Orientation", 4, "ThumbnailOrientation");
        t("ImageLength", 4, "ThumbnailImageLength");
        t("ImageWidth", 4, "ThumbnailImageWidth");
    }
}
