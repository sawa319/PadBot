package O0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class lI0OlIl extends View {
    public final float II;
    public final RectF IIO0;
    public boolean IIl;
    public final Paint IIll;
    public final float Il;
    public boolean IlI;
    public final Paint IlII;
    public final Paint IlIl;
    public final Path IlO0;
    public Bitmap Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final int f47O0;
    public final Paint O00;
    public final Paint O0O;
    public final Paint O0O0;
    public final Paint O0OO;
    public final int OO;
    public final Paint OO0;
    public final Paint OO0O;
    public final float lI;
    public final Path lI0O;
    public final Paint lII;
    public boolean lIl;
    public final Paint lIlI;
    public final Paint lIll;
    public final int ll;
    public String llI;
    public final Paint llII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lI0OlIl(Context context) {
        super(context);
        AbstractC0000a.OO0(context, "context");
        float f = context.getResources().getDisplayMetrics().density;
        this.Il = f;
        int i = (int) (42.0f * f);
        float f2 = i;
        float f3 = f2 / 2.0f;
        this.lI = f3;
        float f4 = 1.5f * f;
        this.II = f4;
        int i2 = (int) ((f4 * 2.0f) + f2);
        this.ll = i2;
        float f5 = f2 + f4;
        this.f47O0 = (int) (f5 + f4);
        this.OO = (int) (f5 + (6.0f * f));
        this.llI = "";
        Paint paint = new Paint(3);
        this.lII = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#0A2415"));
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.O0O = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.argb(95, 0, 0, 0));
        paint3.setStyle(style);
        this.OO0 = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        this.O00 = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        this.IlIl = paint5;
        Paint paint6 = new Paint(1);
        Paint.Style style2 = Paint.Style.STROKE;
        paint6.setStyle(style2);
        paint6.setStrokeWidth(2.2f * f);
        this.lIlI = paint6;
        Paint paint7 = new Paint(1);
        paint7.setColor(Color.argb(125, 0, 0, 0));
        paint7.setStyle(style);
        float f6 = f * 2.0f;
        paint7.setPathEffect(new CornerPathEffect(f6));
        this.IIll = paint7;
        Paint paint8 = new Paint(1);
        paint8.setColor(-1);
        paint8.setStyle(style);
        paint8.setPathEffect(new CornerPathEffect(f6));
        this.llII = paint8;
        Paint paint9 = new Paint(1);
        paint9.setColor(Color.argb(125, 0, 0, 0));
        paint9.setStyle(style);
        this.IlII = paint9;
        Paint paint10 = new Paint(1);
        paint10.setColor(-1);
        paint10.setStyle(style);
        this.lIll = paint10;
        Paint paint11 = new Paint(1);
        paint11.setColor(Color.parseColor("#E8A83D32"));
        paint11.setStyle(style);
        this.O0O0 = paint11;
        Paint paint12 = new Paint(1);
        paint12.setColor(Color.parseColor("#D9FFFFFF"));
        paint12.setStyle(style2);
        paint12.setStrokeWidth(1.0f * f);
        this.OO0O = paint12;
        Paint paint13 = new Paint(1);
        paint13.setColor(-1);
        paint13.setTextSize(f * 8.2f);
        paint13.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        paint13.setTextAlign(Paint.Align.CENTER);
        this.O0OO = paint13;
        this.IlO0 = new Path();
        this.lI0O = new Path();
        this.IIO0 = new RectF();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), 2130771968);
        if (bitmapDecodeResource != null) {
            int i3 = (int) (f2 * 1.08f);
            i = i3 >= i ? i3 : i;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, i, i, true);
            AbstractC0000a.O0O(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            if (bitmapCreateScaledBitmap != bitmapDecodeResource) {
                bitmapDecodeResource.recycle();
            }
            this.Ill = bitmapCreateScaledBitmap;
            float f7 = f4 + f3;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode);
            Matrix matrix = new Matrix();
            float f8 = i / 2.0f;
            matrix.setTranslate((i2 / 2.0f) - f8, f7 - f8);
            bitmapShader.setLocalMatrix(matrix);
            paint.setShader(bitmapShader);
        }
        setContentDescription("GOAT điều khiển bot");
    }

    public final int Il() {
        return this.llI.length() > 0 ? this.OO : this.f47O0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fd A[LOOP:0: B:24:0x00fa->B:26:0x00fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0113  */
    /* JADX WARN: Code duplicated, block: B:33:0x015c  */
    /* JADX WARN: Code duplicated, block: B:36:0x01af  */
    /* JADX WARN: Code duplicated, block: B:43:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String str;
        int iArgb;
        int color;
        float f;
        boolean z;
        Paint paint;
        Paint paint2;
        RectF rectF;
        String str2;
        float f2;
        Paint paint3;
        float fMeasureText;
        float f3;
        float f4;
        int i;
        AbstractC0000a.OO0(canvas, "canvas");
        int i2 = this.ll;
        float f5 = i2 / 2.0f;
        float f6 = this.II;
        float f7 = this.lI;
        float f8 = f6 + f7;
        Paint paint4 = this.lIlI;
        float strokeWidth = f7 - (paint4.getStrokeWidth() / 2.0f);
        float f9 = this.Il;
        canvas.drawCircle(f5, (f9 * 1.1f) + f8, f7, this.OO0);
        canvas.drawCircle(f5, f8, strokeWidth, this.O0O);
        if (this.Ill != null) {
            canvas.drawCircle(f5, f8, strokeWidth, this.lII);
        }
        boolean z2 = this.IIl;
        Paint paint5 = this.IlIl;
        Paint paint6 = this.O00;
        if (!z2) {
            boolean z3 = this.IlI;
            if (z3 && !this.lIl) {
                paint6.setColor(Color.argb(95, 56, 14, 12));
                paint5.setColor(Color.argb(122, 88, 22, 18));
                str = "#F87171";
            } else if (z3 && this.lIl) {
                paint6.setColor(Color.argb(102, 46, 33, 8));
                iArgb = Color.argb(128, 74, 52, 12);
            } else {
                paint6.setColor(Color.argb(90, 8, 28, 18));
                paint5.setColor(Color.argb(115, 6, 24, 15));
                str = "#4ADE80";
            }
            color = Color.parseColor(str);
            paint4.setColor(color);
            canvas.drawCircle(f5, f8, strokeWidth, paint6);
            canvas.drawCircle(f5, f8, 0.56f * strokeWidth, paint5);
            canvas.drawCircle(f5, f8, strokeWidth, paint4);
            f = f9 * 1.1f;
            z = this.IIl;
            paint = this.lIll;
            paint2 = this.IlII;
            rectF = this.IIO0;
            if (z) {
                f3 = 2.1f * f9;
                f4 = 5.8f * f9;
                for (i = -1; i < 2; i++) {
                    float f10 = (i * f4) + f5;
                    canvas.drawCircle(f10, f8 + f, f3, paint2);
                    canvas.drawCircle(f10, f8, f3, paint);
                }
            } else if (this.IlI || this.lIl) {
                float f11 = 0.72f * strokeWidth;
                float f12 = strokeWidth * 0.64f;
                float f13 = f5 - (0.34f * f12);
                float f14 = (f12 * 0.66f) + f5;
                float f15 = f11 * 0.5f;
                float f16 = f8 - f15;
                float f17 = f15 + f8;
                Path path = this.lI0O;
                path.reset();
                path.moveTo(f13, f16 + f);
                path.lineTo(f14, f8 + f);
                path.lineTo(f13, f + f17);
                path.close();
                canvas.drawPath(path, this.IIll);
                Path path2 = this.IlO0;
                path2.reset();
                path2.moveTo(f13, f16);
                path2.lineTo(f14, f8);
                path2.lineTo(f13, f17);
                path2.close();
                canvas.drawPath(path2, this.llII);
            } else {
                float f18 = 0.2f * strokeWidth;
                float f19 = 0.64f * strokeWidth;
                float f20 = 2.2f * f9;
                float f21 = strokeWidth * 0.18f * 0.5f;
                float f22 = (f5 - f21) - f18;
                float f23 = f21 + f5;
                float f24 = f19 * 0.5f;
                float f25 = f8 - f24;
                float f26 = f24 + f8;
                float f27 = f25 + f;
                float f28 = f22 + f18;
                float f29 = f + f26;
                rectF.set(f22, f27, f28, f29);
                canvas.drawRoundRect(rectF, f20, f20, paint2);
                float f30 = f18 + f23;
                rectF.set(f23, f27, f30, f29);
                canvas.drawRoundRect(rectF, f20, f20, paint2);
                rectF.set(f22, f25, f28, f26);
                canvas.drawRoundRect(rectF, f20, f20, paint);
                rectF.set(f23, f25, f30, f26);
                canvas.drawRoundRect(rectF, f20, f20, paint);
            }
            if (this.llI.length() > 0) {
                Paint paint7 = this.O0O0;
                if (this.lIl && this.IlI) {
                    str2 = "#E8A83D32";
                } else {
                    str2 = "#EB9A6A08";
                }
                paint7.setColor(Color.parseColor(str2));
                f2 = i2 - (f9 * 2.0f);
                paint3 = this.O0OO;
                paint3.setTextSize(f9 * 8.2f);
                fMeasureText = paint3.measureText(this.llI);
                if ((f9 * 8.0f) + fMeasureText > f2) {
                    paint3.setTextSize(f9 * 6.8f);
                    fMeasureText = paint3.measureText(this.llI);
                }
                float f31 = (f8 + f7) - (1.0f * f9);
                float fMin = Math.min(f2, Math.max(f9 * 26.0f, (8.0f * f9) + fMeasureText)) / 2.0f;
                float f32 = (f9 * 12.5f) / 2.0f;
                rectF.set(f5 - fMin, f31 - f32, fMin + f5, f31 + f32);
                canvas.drawRoundRect(rectF, f32, f32, paint7);
                canvas.drawRoundRect(rectF, f32, f32, this.OO0O);
                Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                canvas.drawText(this.llI, f5, f31 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint3);
            }
        }
        paint6.setColor(Color.argb(115, 45, 34, 8));
        iArgb = Color.argb(135, 68, 50, 10);
        paint5.setColor(iArgb);
        color = Color.parseColor("#FBBF24");
        paint4.setColor(color);
        canvas.drawCircle(f5, f8, strokeWidth, paint6);
        canvas.drawCircle(f5, f8, 0.56f * strokeWidth, paint5);
        canvas.drawCircle(f5, f8, strokeWidth, paint4);
        f = f9 * 1.1f;
        z = this.IIl;
        paint = this.lIll;
        paint2 = this.IlII;
        rectF = this.IIO0;
        if (z) {
            f3 = 2.1f * f9;
            f4 = 5.8f * f9;
            while (i < 2) {
                float f110 = (i * f4) + f5;
                canvas.drawCircle(f110, f8 + f, f3, paint2);
                canvas.drawCircle(f110, f8, f3, paint);
            }
        } else if (this.IlI) {
            float f111 = 0.72f * strokeWidth;
            float f112 = strokeWidth * 0.64f;
            float f113 = f5 - (0.34f * f112);
            float f114 = (f112 * 0.66f) + f5;
            float f115 = f111 * 0.5f;
            float f116 = f8 - f115;
            float f117 = f115 + f8;
            Path path3 = this.lI0O;
            path3.reset();
            path3.moveTo(f113, f116 + f);
            path3.lineTo(f114, f8 + f);
            path3.lineTo(f113, f + f117);
            path3.close();
            canvas.drawPath(path3, this.IIll);
            Path path4 = this.IlO0;
            path4.reset();
            path4.moveTo(f113, f116);
            path4.lineTo(f114, f8);
            path4.lineTo(f113, f117);
            path4.close();
            canvas.drawPath(path4, this.llII);
        } else {
            float f118 = 0.72f * strokeWidth;
            float f119 = strokeWidth * 0.64f;
            float f1110 = f5 - (0.34f * f119);
            float f1111 = (f119 * 0.66f) + f5;
            float f1112 = f118 * 0.5f;
            float f1113 = f8 - f1112;
            float f1114 = f1112 + f8;
            Path path5 = this.lI0O;
            path5.reset();
            path5.moveTo(f1110, f1113 + f);
            path5.lineTo(f1111, f8 + f);
            path5.lineTo(f1110, f + f1114);
            path5.close();
            canvas.drawPath(path5, this.IIll);
            Path path6 = this.IlO0;
            path6.reset();
            path6.moveTo(f1110, f1113);
            path6.lineTo(f1111, f8);
            path6.lineTo(f1110, f1114);
            path6.close();
            canvas.drawPath(path6, this.llII);
        }
        if (this.llI.length() > 0) {
            Paint paint8 = this.O0O0;
            if (this.lIl) {
                str2 = "#EB9A6A08";
            } else {
                str2 = "#EB9A6A08";
            }
            paint8.setColor(Color.parseColor(str2));
            f2 = i2 - (f9 * 2.0f);
            paint3 = this.O0OO;
            paint3.setTextSize(f9 * 8.2f);
            fMeasureText = paint3.measureText(this.llI);
            if ((f9 * 8.0f) + fMeasureText > f2) {
                paint3.setTextSize(f9 * 6.8f);
                fMeasureText = paint3.measureText(this.llI);
            }
            float f33 = (f8 + f7) - (1.0f * f9);
            float fMin2 = Math.min(f2, Math.max(f9 * 26.0f, (8.0f * f9) + fMeasureText)) / 2.0f;
            float f34 = (f9 * 12.5f) / 2.0f;
            rectF.set(f5 - fMin2, f33 - f34, fMin2 + f5, f33 + f34);
            canvas.drawRoundRect(rectF, f34, f34, paint8);
            canvas.drawRoundRect(rectF, f34, f34, this.OO0O);
            Paint.FontMetrics fontMetrics2 = paint3.getFontMetrics();
            canvas.drawText(this.llI, f5, f33 - ((fontMetrics2.ascent + fontMetrics2.descent) / 2.0f), paint3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.ll, Il());
    }
}
