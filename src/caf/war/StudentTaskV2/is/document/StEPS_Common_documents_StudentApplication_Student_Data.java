package caf.war.StudentTaskV2.is.document;

 import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class StEPS_Common_documents_StudentApplication_Student_Data extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "StEPS_Common.documents.StudentApplication:Student_Data";

	// Used by Designer to access the source document.
	 @SuppressWarnings("unused")
	private static final String DOCUMENT_SRC = "http://172.26.33.73:5555";
	private java.lang.String studRefNum;
	private java.lang.String forenames;
	private java.lang.String surname;
	private java.lang.String studCrseYearId;
	private java.lang.String sessionCode;
	private java.lang.String instCode;
	private java.lang.String instName;
	private java.lang.String crseCode;
	private java.lang.String crseName;
	private java.lang.String nino;
	private java.lang.String slc_ref_no;
	private java.lang.String dob;
	private java.lang.String sortableDob;
	public static String[][] FIELD_NAMES = new String[][] {{"studRefNum", "studRefNum"},{"forenames", "forenames"},{"surname", "surname"},{"studCrseYearId", "studCrseYearId"},{"sessionCode", "sessionCode"},{"instCode", "instCode"},{"instName", "instName"},{"crseCode", "crseCode"},{"crseName", "crseName"},{"nino", "nino"},{"slc_ref_no", "slc_ref_no"},{"dob", "dob"},{"sortableDob", "sortableDob"},{"postCode", "postCode"},
	};
	private java.lang.String postCode;
 
	
	public StEPS_Common_documents_StudentApplication_Student_Data() {
	}


	public java.lang.String getStudRefNum()  {
		
		return studRefNum;
	}


	public void setStudRefNum(java.lang.String studRefNum)  {
		this.studRefNum = studRefNum;
	}


	public java.lang.String getForenames()  {
		
		return forenames;
	}


	public void setForenames(java.lang.String forenames)  {
		this.forenames = forenames;
	}


	public java.lang.String getSurname()  {
		
		return surname;
	}


	public void setSurname(java.lang.String surname)  {
		this.surname = surname;
	}


	public java.lang.String getStudCrseYearId()  {
		
		return studCrseYearId;
	}


	public void setStudCrseYearId(java.lang.String studCrseYearId)  {
		this.studCrseYearId = studCrseYearId;
	}


	public java.lang.String getSessionCode()  {
		
		return sessionCode;
	}


	public void setSessionCode(java.lang.String sessionCode)  {
		this.sessionCode = sessionCode;
	}


	public java.lang.String getInstCode()  {
		
		return instCode;
	}


	public void setInstCode(java.lang.String instCode)  {
		this.instCode = instCode;
	}


	public java.lang.String getInstName()  {
		
		return instName;
	}


	public void setInstName(java.lang.String instName)  {
		this.instName = instName;
	}


	public java.lang.String getCrseCode()  {
		
		return crseCode;
	}


	public void setCrseCode(java.lang.String crseCode)  {
		this.crseCode = crseCode;
	}


	public java.lang.String getCrseName()  {
		
		return crseName;
	}


	public void setCrseName(java.lang.String crseName)  {
		this.crseName = crseName;
	}


	public java.lang.String getNino()  {
		
		return nino;
	}


	public void setNino(java.lang.String nino)  {
		this.nino = nino;
	}


	public java.lang.String getSlc_ref_no()  {
		
		return slc_ref_no;
	}


	public void setSlc_ref_no(java.lang.String slc_ref_no)  {
		this.slc_ref_no = slc_ref_no;
	}


	public java.lang.String getDob()  {
		
		return dob;
	}


	public void setDob(java.lang.String dob)  {
		this.dob = dob;
	}


	public java.lang.String getSortableDob()  {
		
		return sortableDob;
	}


	public void setSortableDob(java.lang.String sortableDob)  {
		this.sortableDob = sortableDob;
	}


	public java.lang.String getPostCode()  {
		
		return postCode;
	}


	public void setPostCode(java.lang.String postCode)  {
		this.postCode = postCode;
	}
	
	

}