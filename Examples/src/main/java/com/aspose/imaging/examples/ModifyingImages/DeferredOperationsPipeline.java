package com.aspose.imaging.examples.ModifyingImages;

import com.aspose.imaging.Image;
import com.aspose.imaging.ImagePipeline;
import com.aspose.imaging.Point;
import com.aspose.imaging.RasterImage;
import com.aspose.imaging.examples.Logger;
import com.aspose.imaging.examples.Utils;
import com.aspose.imaging.imagefilters.filteroptions.BlendingMode;

public class DeferredOperationsPipeline
{
    public static void main(String[] args)
    {
        Logger.startExample("DeferredOperationsPipeline");
        // The path to the document directory.
        String dataDir = Utils.getSharedDataDir() + "ModifyingImages/";
        // Load an existing WMF image
        String backgroundFilePath = dataDir + "background.png";
        String firstOverlayFilePath = dataDir + "overlay-1.png";
        String secondOverlayFilePath = dataDir + "overlay-2.png";
        String outputFilePath = Utils.getOutDir() + "result.png";

        try (RasterImage background = (RasterImage) Image.load(backgroundFilePath);
             RasterImage firstOverlay = (RasterImage)Image.load(firstOverlayFilePath);
             RasterImage secondOverlay = (RasterImage)Image.load(secondOverlayFilePath))
        {
            ImagePipeline pipeline = new ImagePipeline();

            pipeline.blend(background, firstOverlay, new Point(0, 0));
            pipeline.blend(
                    background,
                    secondOverlay,
                    BlendingMode.SCREEN,
                    new Point(100, 0));

            // The target image is not changed before this call.
            pipeline.applyPendingChanges();
            background.save(outputFilePath);
        }

        Utils.deleteFile(outputFilePath);

        Logger.endExample();
    }
}
