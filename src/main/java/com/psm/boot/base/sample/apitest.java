package com.psm.boot.base.sample;

import org.joda.time.DateTime;

import com.aspose.cad.Image;
import com.aspose.cad.imageoptions.CadRasterizationOptions;
import com.aspose.cad.imageoptions.TiffOptions;

public class apitest {
	public static void main(String[] args) {
		// 
		System.out.println(">>>>>>>>>>>>> START " + DateTime.now());
		Image image = Image.load("C:\\WORKFOLDER\\test.dwg");

		// create an instance of CadRasterizationOptions and set page height & width
		CadRasterizationOptions rasterizationOptions = new CadRasterizationOptions();
		rasterizationOptions.setPageWidth(400);
		rasterizationOptions.setPageHeight(700);

		// create an instance of PngOptions
		TiffOptions options = new TiffOptions(0);

		// set the VectorRasterizationOptions property as CadRasterizationOptions
		options.setVectorRasterizationOptions(rasterizationOptions);

		// export DWG to PNG
		image.save("C:\\WORKFOLDER\\test6.png", options); 
		System.out.println(">>>>>>>>>>>>> END " + DateTime.now());
	}
}
