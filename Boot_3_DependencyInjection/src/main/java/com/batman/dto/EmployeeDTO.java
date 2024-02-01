package com.batman.dto;


public class EmployeeDTO {
		  private Integer eid;
		  private String ename;
		  private Integer eage;
		  private String eloc;
		@Override
		public String toString() {
			return "EmployeeBO [eid=" + eid + ", ename=" + ename + ", eage=" + eage + ", eloc=" + eloc + "]";
		}
		public Integer getEid() {
			return eid;
		}
		public void setEid(Integer eid) {
			this.eid = eid;
		}
		public String getEname() {
			return ename;
		}
		public void setEname(String ename) {
			this.ename = ename;
		}
		public Integer getEage() {
			return eage;
		}
		public void setEage(Integer eage) {
			this.eage = eage;
		}
		public String getEloc() {
			return eloc;
		}
		public void setEloc(String eloc) {
			this.eloc = eloc;
		}

}
