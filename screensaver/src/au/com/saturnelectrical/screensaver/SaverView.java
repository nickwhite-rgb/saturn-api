package au.com.saturnelectrical.screensaver;

import android.content.Context;
import android.graphics.*;
import android.os.SystemClock;
import android.view.View;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** White logo, clock and date drifting slowly over black, to avoid burn-in. */
public class SaverView extends View {
    private final Bitmap logo;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final long start = SystemClock.uptimeMillis();

    public SaverView(Context c) {
        super(c);
        logo = BitmapFactory.decodeResource(getResources(), R.drawable.logo);
        paint.setTextAlign(Paint.Align.CENTER);
    }

    /** Position that bounces back and forth between 0 and range. */
    private static float bounce(float distance, float range) {
        if (range <= 0) return 0;
        float p = distance % (2 * range);
        return p <= range ? p : 2 * range - p;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        canvas.drawColor(Color.BLACK);
        float w = getWidth(), h = getHeight();
        float logoW = Math.min(w * 0.55f, h * 0.9f);
        float logoH = logoW * logo.getHeight() / logo.getWidth();
        float timeSize = logoH * 0.7f, dateSize = logoH * 0.2f;
        float blockH = logoH + timeSize * 1.15f + dateSize * 1.6f;

        float travelled = (SystemClock.uptimeMillis() - start) / 1000f * w * 0.012f;
        float x = bounce(travelled + (w - logoW) / 2, w - logoW);
        float y = bounce(travelled * 0.7f + (h - blockH) / 2, h - blockH);

        paint.setColor(Color.WHITE);
        canvas.drawBitmap(logo, null, new RectF(x, y, x + logoW, y + logoH), paint);
        Date now = new Date();
        paint.setTextSize(timeSize);
        canvas.drawText(new SimpleDateFormat("h:mm a", Locale.US).format(now).toLowerCase(Locale.US),
                x + logoW / 2, y + logoH + timeSize * 1.05f, paint);
        paint.setTextSize(dateSize);
        paint.setColor(Color.rgb(170, 170, 170));
        canvas.drawText(new SimpleDateFormat("EEEE d MMMM", new Locale("en", "AU")).format(now),
                x + logoW / 2, y + logoH + timeSize * 1.15f + dateSize * 1.3f, paint);

        postInvalidateDelayed(50);
    }
}
