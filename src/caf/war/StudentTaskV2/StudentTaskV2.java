/**
 * 
 */
package caf.war.StudentTaskV2;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ApplicationScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU-User
 *
 */
@ManagedBean(name = "StudentTaskV2")
@ApplicationScoped
@DTManagedBean(displayName = "StudentTaskV2", beanType = BeanType.APPLICATION)
public class StudentTaskV2 extends com.webmethods.caf.faces.bean.BaseApplicationBean 
{
	public StudentTaskV2()
	{
		super();
		setCategoryName( "CafApplication" );
		setSubCategoryName( "StudentTaskV2" );
	}
}