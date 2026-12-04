package com.aspose.imaging.examples.ModifyingImages;

import com.aspose.imaging.Image;
import com.aspose.imaging.ImagePipeline;
import com.aspose.imaging.Point;
import com.aspose.imaging.RasterImage;
import com.aspose.imaging.examples.Logger;
import com.aspose.imaging.examples.Utils;
import com.aspose.imaging.imagefilters.filteroptions.BlendingMode;

public class SupportPSBlendingModes
{
    public static void main(String[] args)
    {
        Logger.startExample("SupportPSBlendingModes");
        // The path to the document directory.
        String dataDir = Utils.getSharedDataDir() + "ModifyingImages/";
        // Load an existing WMF image
        String backgroundFilePath = dataDir + "background1.png";
        String overlayFilePath = dataDir + "overlay.png";
        String outputFilePath = Utils.getOutDir() + "multiply-result.png";

        try (RasterImage background = (RasterImage) Image.load(backgroundFilePath);
             RasterImage overlay = (RasterImage)Image.load(overlayFilePath))
        {
            ImagePipeline pipeline = new ImagePipeline();

            pipeline.blend(
                    background,
                    overlay,
                    BlendingMode.MULTIPLY,
                    new Point(50, 50), (byte) 192
            );

            // The target image is not changed before this call.
            pipeline.applyPendingChanges();
            background.save(outputFilePath);
        }

        Utils.deleteFile(outputFilePath);

        Logger.endExample();
    }
}
