package com.event_driven_architecture.INVENTORY_MANAGEMENT.utill;

import org.springframework.beans.BeanUtils;

public class BasicUtill {

	
	public static <T> T copyProperties(Object source, T target) {
		try {
			BeanUtils.copyProperties(source, target);
			return target;
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
		return null;
	}
}
