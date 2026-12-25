package au.com.saturnelectrical.screensaver;

import android.service.dreams.DreamService;

public class SaturnDream extends DreamService {
    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setInteractive(false);   // any touch wakes the screen
        setFullscreen(true);
        setContentView(new SaverView(this));
    }
}
