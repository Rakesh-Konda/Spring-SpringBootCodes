package com.DispatcherConfir;

import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import com.Congif.Config;

public class DispatcherServletConfig extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?> @Nullable [] getRootConfigClasses() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Class<?> @Nullable [] getServletConfigClasses() {
		Class [] ConfigClass = {Config.class};
		return ConfigClass;
	}

	@Override
	protected String[] getServletMappings() {
		String[] url = {"/ftp/*"};
		return url;
	}

}
