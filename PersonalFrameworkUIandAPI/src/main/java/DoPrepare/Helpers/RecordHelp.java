package DoPrepare.Helpers;

import DoPrepare.Utils.LogUtils;
import org.monte.media.Format;
import org.monte.media.Registry;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.monte.media.AudioFormatKeys.EncodingKey;
import static org.monte.media.AudioFormatKeys.FrameRateKey;
import static org.monte.media.AudioFormatKeys.KeyFrameIntervalKey;
import static org.monte.media.AudioFormatKeys.MIME_AVI;
import static org.monte.media.AudioFormatKeys.MediaType;
import static org.monte.media.AudioFormatKeys.MediaTypeKey;
import static org.monte.media.AudioFormatKeys.MimeTypeKey;
import static org.monte.media.VideoFormatKeys.CompressorNameKey;
import static org.monte.media.VideoFormatKeys.DepthKey;
import static org.monte.media.VideoFormatKeys.ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE;
import static org.monte.media.VideoFormatKeys.QualityKey;

public class RecordHelp extends ScreenRecorder {

    private static final String PROJECT_PATH = System.getProperty("user.dir") + "/";
    private static final ThreadLocal<RecordHelp> SCREEN_RECORDER = new ThreadLocal<>();
    private static final ThreadLocal<File> LATEST_AVI_FILE = new ThreadLocal<>();

    private final String name;
    private File recordedAviFile;

    public RecordHelp(GraphicsConfiguration cfg,
                      Rectangle captureArea,
                      Format fileFormat,
                      Format screenFormat,
                      Format mouseFormat,
                      Format audioFormat,
                      File movieFolder,
                      String name) throws IOException, AWTException {
        super(cfg, captureArea, fileFormat, screenFormat, mouseFormat, audioFormat, movieFolder);
        this.name = name;
        PropertiesHelper.loadAllFiles();
    }

    @Override
    protected File createMovieFile(Format fileFormat) throws IOException {
        if (!movieFolder.exists()) {
            movieFolder.mkdirs();
        } else if (!movieFolder.isDirectory()) {
            throw new IOException("\"" + movieFolder + "\" is not a directory.");
        }

        String extension = Registry.getInstance().getExtension(fileFormat);
        String timestamp = new SimpleDateFormat("dd-MM-yyyy HH-mm-ss").format(new Date());

        recordedAviFile = new File(movieFolder, name + "_" + timestamp + "." + extension);
        return recordedAviFile;
    }

    public static void startRecord(String methodName) throws Exception {
        PropertiesHelper.loadAllFiles();
        clearLatestAviFile();

        RecordHelp existingRecorder = SCREEN_RECORDER.get();
        if (existingRecorder != null) {
            LogUtils.warn("A recorder instance already exists for current thread. It will be stopped before starting a new one.");
            stopRecord();
        }

        File videoFolder = new File(
                PROJECT_PATH + PropertiesHelper.getValue("exportVideoPath")
        );

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Rectangle captureSize = new Rectangle(0, 0, screenSize.width, screenSize.height);

        GraphicsConfiguration gc = GraphicsEnvironment
                .getLocalGraphicsEnvironment()
                .getDefaultScreenDevice()
                .getDefaultConfiguration();

        RecordHelp recorder = new RecordHelp(
                gc,
                captureSize,
                new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
                new Format(
                        MediaTypeKey, MediaType.VIDEO,
                        EncodingKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        CompressorNameKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        DepthKey, 24,
                        FrameRateKey, Rational.valueOf(15),
                        QualityKey, 1.0f,
                        KeyFrameIntervalKey, 15 * 60
                ),
                new Format(
                        MediaTypeKey, MediaType.VIDEO,
                        EncodingKey, "black",
                        FrameRateKey, Rational.valueOf(30)
                ),
                null,
                videoFolder,
                methodName
        );

        SCREEN_RECORDER.set(recorder);
        recorder.start();
        LogUtils.info("Screen recording started for: " + methodName);
    }

    public static void stopRecord() {
        RecordHelp recorder = SCREEN_RECORDER.get();

        if (recorder == null) {
            LogUtils.warn("No ScreenRecorder instance found to stop.");
            return;
        }

        try {
            recorder.stop();
            LogUtils.info("Screen recording stopped.");

            if (recorder.recordedAviFile != null && recorder.recordedAviFile.exists()) {
                LATEST_AVI_FILE.set(recorder.recordedAviFile);
                LogUtils.info("AVI file created: " + recorder.recordedAviFile.getAbsolutePath());
            } else {
                LogUtils.warn("Recorded AVI file was not found after stopping recorder.");
            }
        } catch (Exception e) {
            LogUtils.error("Error while stopping screen recording.");
            LogUtils.error(e);
        } finally {
            SCREEN_RECORDER.remove();
        }
    }

    public static File getLatestAviFile() {
        return LATEST_AVI_FILE.get();
    }

    public static void clearLatestAviFile() {
        LATEST_AVI_FILE.remove();
    }
}