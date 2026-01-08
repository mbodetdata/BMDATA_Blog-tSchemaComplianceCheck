// ============================================================================
//
// Copyright (c) 2006-2015, Talaxie SA.
//
// Le code source a été automatiquement généré par_Talaxie Open Studio for Data Integration
// / Soumis à la Licence Apache, Version 2.0 (la "Licence").
// votre utilisation de ce fichier doit respecter les termes de la Licence.
// Vous pouvez obtenir une copie de la Licence sur
// http://www.apache.org/licenses/LICENSE-2.0
// 
// Sauf lorsqu'explicitement prévu par la loi en vigueur ou accepté par écrit, le logiciel
// distribué sous la Licence est distribué "TEL QUEL",
// SANS GARANTIE OU CONDITION D'AUCUNE SORTE, expresse ou implicite.
// Consultez la Licence pour connaître la terminologie spécifique régissant les autorisations et
// les limites prévues par la Licence.

package controle_de_schema.tschemacompliancecheck_0_1;

import routines.Numeric;
import routines.DataOperation;
import routines.TalendDataGenerator;
import routines.TalendStringUtil;
import routines.TalendString;
import routines.StringHandling;
import routines.Relational;
import routines.TalendDate;
import routines.Mathematical;
import routines.system.*;
import routines.system.api.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.math.BigDecimal;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.Comparator;

//the import part of tJava_1
//import java.util.List;

@SuppressWarnings("unused")

/**
 * Job: tSchemaComplianceCheck Purpose: Exemple d'utilisation du
 * tChemaCOmplianceCheck<br>
 * Description: Job de démonstration <br>
 * 
 * @author m.bodet@bmdata.fr
 * @version 202510
 * @status
 */
public class tSchemaComplianceCheck implements TalendJob {

	protected static void logIgnoredError(String message, Throwable cause) {
		System.err.println(message);
		if (cause != null) {
			cause.printStackTrace();
		}

	}

	public final Object obj = new Object();

	// for transmiting parameters purpose
	private Object valueObject = null;

	public Object getValueObject() {
		return this.valueObject;
	}

	public void setValueObject(Object valueObject) {
		this.valueObject = valueObject;
	}

	private final static String defaultCharset = java.nio.charset.Charset.defaultCharset().name();

	private final static String utf8Charset = "UTF-8";

	// contains type for every context property
	public class PropertiesWithType extends java.util.Properties {
		private static final long serialVersionUID = 1L;
		private java.util.Map<String, String> propertyTypes = new java.util.HashMap<>();

		public PropertiesWithType(java.util.Properties properties) {
			super(properties);
		}

		public PropertiesWithType() {
			super();
		}

		public void setContextType(String key, String type) {
			propertyTypes.put(key, type);
		}

		public String getContextType(String key) {
			return propertyTypes.get(key);
		}
	}

	// create and load default properties
	private java.util.Properties defaultProps = new java.util.Properties();

	// create application properties with default
	public class ContextProperties extends PropertiesWithType {

		private static final long serialVersionUID = 1L;

		public ContextProperties(java.util.Properties properties) {
			super(properties);
		}

		public ContextProperties() {
			super();
		}

		public void synchronizeContext() {

			if (sCheminDossierTravail != null) {

				this.setProperty("sCheminDossierTravail", sCheminDossierTravail.toString());

			}

			if (sDossierIN != null) {

				this.setProperty("sDossierIN", sDossierIN.toString());

			}

			if (sDossierOUT != null) {

				this.setProperty("sDossierOUT", sDossierOUT.toString());

			}

			if (sFichierPersonnes != null) {

				this.setProperty("sFichierPersonnes", sFichierPersonnes.toString());

			}

			if (sFichierAdresses != null) {

				this.setProperty("sFichierAdresses", sFichierAdresses.toString());

			}

			if (sCheminFichierPersonnesIN != null) {

				this.setProperty("sCheminFichierPersonnesIN", sCheminFichierPersonnesIN.toString());

			}

			if (sCheminFichierAdressesIN != null) {

				this.setProperty("sCheminFichierAdressesIN", sCheminFichierAdressesIN.toString());

			}

			if (bDebug != null) {

				this.setProperty("bDebug", bDebug.toString());

			}

		}

		// if the stored or passed value is "<TALEND_NULL>" string, it mean null
		public String getStringValue(String key) {
			String origin_value = this.getProperty(key);
			if (NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY.equals(origin_value)) {
				return null;
			}
			return origin_value;
		}

		public String sCheminDossierTravail;

		public String getSCheminDossierTravail() {
			return this.sCheminDossierTravail;
		}

		public String sDossierIN;

		public String getSDossierIN() {
			return this.sDossierIN;
		}

		public String sDossierOUT;

		public String getSDossierOUT() {
			return this.sDossierOUT;
		}

		public String sFichierPersonnes;

		public String getSFichierPersonnes() {
			return this.sFichierPersonnes;
		}

		public String sFichierAdresses;

		public String getSFichierAdresses() {
			return this.sFichierAdresses;
		}

		public String sCheminFichierPersonnesIN;

		public String getSCheminFichierPersonnesIN() {
			return this.sCheminFichierPersonnesIN;
		}

		public String sCheminFichierAdressesIN;

		public String getSCheminFichierAdressesIN() {
			return this.sCheminFichierAdressesIN;
		}

		public Boolean bDebug;

		public Boolean getBDebug() {
			return this.bDebug;
		}
	}

	protected ContextProperties context = new ContextProperties(); // will be instanciated by MS.

	public ContextProperties getContext() {
		return this.context;
	}

	private final String jobVersion = "0.1";
	private final String jobName = "tSchemaComplianceCheck";
	private final String projectName = "CONTROLE_DE_SCHEMA";
	public Integer errorCode = null;
	private String currentComponent = "";

	private String cLabel = null;

	private final java.util.Map<String, Object> globalMap = new java.util.HashMap<String, Object>();
	private final static java.util.Map<String, Object> junitGlobalMap = new java.util.HashMap<String, Object>();

	private final java.util.Map<String, Long> start_Hash = new java.util.HashMap<String, Long>();
	private final java.util.Map<String, Long> end_Hash = new java.util.HashMap<String, Long>();
	private final java.util.Map<String, Boolean> ok_Hash = new java.util.HashMap<String, Boolean>();
	public final java.util.List<String[]> globalBuffer = new java.util.ArrayList<String[]>();

	private RunStat runStat = new RunStat();

	// OSGi DataSource
	private final static String KEY_DB_DATASOURCES = "KEY_DB_DATASOURCES";

	private final static String KEY_DB_DATASOURCES_RAW = "KEY_DB_DATASOURCES_RAW";

	public void setDataSources(java.util.Map<String, javax.sql.DataSource> dataSources) {
		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		for (java.util.Map.Entry<String, javax.sql.DataSource> dataSourceEntry : dataSources.entrySet()) {
			talendDataSources.put(dataSourceEntry.getKey(),
					new routines.system.TalendDataSource(dataSourceEntry.getValue()));
		}
		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}

	public void setDataSourceReferences(List serviceReferences) throws Exception {

		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		java.util.Map<String, javax.sql.DataSource> dataSources = new java.util.HashMap<String, javax.sql.DataSource>();

		for (java.util.Map.Entry<String, javax.sql.DataSource> entry : BundleUtils
				.getServices(serviceReferences, javax.sql.DataSource.class).entrySet()) {
			dataSources.put(entry.getKey(), entry.getValue());
			talendDataSources.put(entry.getKey(), new routines.system.TalendDataSource(entry.getValue()));
		}

		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}

	private final java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
	private final java.io.PrintStream errorMessagePS = new java.io.PrintStream(new java.io.BufferedOutputStream(baos));

	public String getExceptionStackTrace() {
		if ("failure".equals(this.getStatus())) {
			errorMessagePS.flush();
			return baos.toString();
		}
		return null;
	}

	private Exception exception;

	public Exception getException() {
		if ("failure".equals(this.getStatus())) {
			return this.exception;
		}
		return null;
	}

	private class TalendException extends Exception {

		private static final long serialVersionUID = 1L;

		private java.util.Map<String, Object> globalMap = null;
		private Exception e = null;

		private String currentComponent = null;
		private String cLabel = null;

		private String virtualComponentName = null;

		public void setVirtualComponentName(String virtualComponentName) {
			this.virtualComponentName = virtualComponentName;
		}

		private TalendException(Exception e, String errorComponent, final java.util.Map<String, Object> globalMap) {
			this.currentComponent = errorComponent;
			this.globalMap = globalMap;
			this.e = e;
		}

		private TalendException(Exception e, String errorComponent, String errorComponentLabel,
				final java.util.Map<String, Object> globalMap) {
			this(e, errorComponent, globalMap);
			this.cLabel = errorComponentLabel;
		}

		public Exception getException() {
			return this.e;
		}

		public String getCurrentComponent() {
			return this.currentComponent;
		}

		public String getExceptionCauseMessage(Exception e) {
			Throwable cause = e;
			String message = null;
			int i = 10;
			while (null != cause && 0 < i--) {
				message = cause.getMessage();
				if (null == message) {
					cause = cause.getCause();
				} else {
					break;
				}
			}
			if (null == message) {
				message = e.getClass().getName();
			}
			return message;
		}

		@Override
		public void printStackTrace() {
			if (!(e instanceof TalendException || e instanceof TDieException)) {
				if (virtualComponentName != null && currentComponent.indexOf(virtualComponentName + "_") == 0) {
					globalMap.put(virtualComponentName + "_ERROR_MESSAGE", getExceptionCauseMessage(e));
				}
				globalMap.put(currentComponent + "_ERROR_MESSAGE", getExceptionCauseMessage(e));
				System.err.println("Exception in component " + currentComponent + " (" + jobName + ")");
			}
			if (!(e instanceof TDieException)) {
				if (e instanceof TalendException) {
					e.printStackTrace();
				} else {
					e.printStackTrace();
					e.printStackTrace(errorMessagePS);
					tSchemaComplianceCheck.this.exception = e;
				}
			}
			if (!(e instanceof TalendException)) {
				try {
					for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
						if (m.getName().compareTo(currentComponent + "_error") == 0) {
							m.invoke(tSchemaComplianceCheck.this, new Object[] { e, currentComponent, globalMap });
							break;
						}
					}

					if (!(e instanceof TDieException)) {
					}
				} catch (Exception e) {
					this.e.printStackTrace();
				}
			}
		}
	}

	public void tFileInputDelimited_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tLogRow_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tSchemaComplianceCheck_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tConvertType_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tLogRow_3_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tLogRow_7_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputDelimited_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tLogRow_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tSchemaComplianceCheck_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tConvertType_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tLogRow_5_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJava_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tJava_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tPrejob_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tPrejob_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_Adresses_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputDelimited_1_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tFileInputDelimited_2_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tJava_1_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tPrejob_1_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public static class OUTStruct implements routines.system.IPersistableRow<OUTStruct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public Boolean nomIsNullable() {
			return true;
		}

		public Boolean nomIsKey() {
			return false;
		}

		public Integer nomLength() {
			return 30;
		}

		public Integer nomPrecision() {
			return 0;
		}

		public String nomDefault() {

			return null;

		}

		public String nomComment() {

			return "";

		}

		public String nomPattern() {

			return "";

		}

		public String nomOriginalDbColumnName() {

			return "nom";

		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public Boolean prenomIsNullable() {
			return true;
		}

		public Boolean prenomIsKey() {
			return false;
		}

		public Integer prenomLength() {
			return 30;
		}

		public Integer prenomPrecision() {
			return 0;
		}

		public String prenomDefault() {

			return null;

		}

		public String prenomComment() {

			return "";

		}

		public String prenomPattern() {

			return "";

		}

		public String prenomOriginalDbColumnName() {

			return "prenom";

		}

		public java.util.Date date_de_naissance;

		public java.util.Date getDate_de_naissance() {
			return this.date_de_naissance;
		}

		public Boolean date_de_naissanceIsNullable() {
			return true;
		}

		public Boolean date_de_naissanceIsKey() {
			return false;
		}

		public Integer date_de_naissanceLength() {
			return null;
		}

		public Integer date_de_naissancePrecision() {
			return 0;
		}

		public String date_de_naissanceDefault() {

			return null;

		}

		public String date_de_naissanceComment() {

			return "";

		}

		public String date_de_naissancePattern() {

			return "dd/MM/yyyy";

		}

		public String date_de_naissanceOriginalDbColumnName() {

			return "date_de_naissance";

		}

		public String email;

		public String getEmail() {
			return this.email;
		}

		public Boolean emailIsNullable() {
			return true;
		}

		public Boolean emailIsKey() {
			return false;
		}

		public Integer emailLength() {
			return 30;
		}

		public Integer emailPrecision() {
			return 0;
		}

		public String emailDefault() {

			return null;

		}

		public String emailComment() {

			return "";

		}

		public String emailPattern() {

			return "";

		}

		public String emailOriginalDbColumnName() {

			return "email";

		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public Boolean telephoneIsNullable() {
			return true;
		}

		public Boolean telephoneIsKey() {
			return false;
		}

		public Integer telephoneLength() {
			return 10;
		}

		public Integer telephonePrecision() {
			return 0;
		}

		public String telephoneDefault() {

			return null;

		}

		public String telephoneComment() {

			return "";

		}

		public String telephonePattern() {

			return "";

		}

		public String telephoneOriginalDbColumnName() {

			return "telephone";

		}

		public Boolean actif;

		public Boolean getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		public String sexe;

		public String getSexe() {
			return this.sexe;
		}

		public Boolean sexeIsNullable() {
			return true;
		}

		public Boolean sexeIsKey() {
			return false;
		}

		public Integer sexeLength() {
			return 1;
		}

		public Integer sexePrecision() {
			return 0;
		}

		public String sexeDefault() {

			return null;

		}

		public String sexeComment() {

			return "";

		}

		public String sexePattern() {

			return "";

		}

		public String sexeOriginalDbColumnName() {

			return "sexe";

		}

		public Double salaire;

		public Double getSalaire() {
			return this.salaire;
		}

		public Boolean salaireIsNullable() {
			return true;
		}

		public Boolean salaireIsKey() {
			return false;
		}

		public Integer salaireLength() {
			return null;
		}

		public Integer salairePrecision() {
			return 0;
		}

		public String salaireDefault() {

			return null;

		}

		public String salaireComment() {

			return "";

		}

		public String salairePattern() {

			return "";

		}

		public String salaireOriginalDbColumnName() {

			return "salaire";

		}

		public Integer nb_enfants;

		public Integer getNb_enfants() {
			return this.nb_enfants;
		}

		public Boolean nb_enfantsIsNullable() {
			return true;
		}

		public Boolean nb_enfantsIsKey() {
			return false;
		}

		public Integer nb_enfantsLength() {
			return 1;
		}

		public Integer nb_enfantsPrecision() {
			return 0;
		}

		public String nb_enfantsDefault() {

			return null;

		}

		public String nb_enfantsComment() {

			return "";

		}

		public String nb_enfantsPattern() {

			return "";

		}

		public String nb_enfantsOriginalDbColumnName() {

			return "nb_enfants";

		}

		public java.util.Date date_inscription;

		public java.util.Date getDate_inscription() {
			return this.date_inscription;
		}

		public Boolean date_inscriptionIsNullable() {
			return true;
		}

		public Boolean date_inscriptionIsKey() {
			return false;
		}

		public Integer date_inscriptionLength() {
			return null;
		}

		public Integer date_inscriptionPrecision() {
			return 0;
		}

		public String date_inscriptionDefault() {

			return null;

		}

		public String date_inscriptionComment() {

			return "";

		}

		public String date_inscriptionPattern() {

			return "dd/MM/yyyy";

		}

		public String date_inscriptionOriginalDbColumnName() {

			return "date_inscription";

		}

		public String statut_client;

		public String getStatut_client() {
			return this.statut_client;
		}

		public Boolean statut_clientIsNullable() {
			return true;
		}

		public Boolean statut_clientIsKey() {
			return false;
		}

		public Integer statut_clientLength() {
			return 10;
		}

		public Integer statut_clientPrecision() {
			return 0;
		}

		public String statut_clientDefault() {

			return null;

		}

		public String statut_clientComment() {

			return "";

		}

		public String statut_clientPattern() {

			return "";

		}

		public String statut_clientOriginalDbColumnName() {

			return "statut_client";

		}

		public Boolean newsletter;

		public Boolean getNewsletter() {
			return this.newsletter;
		}

		public Boolean newsletterIsNullable() {
			return true;
		}

		public Boolean newsletterIsKey() {
			return false;
		}

		public Integer newsletterLength() {
			return null;
		}

		public Integer newsletterPrecision() {
			return 0;
		}

		public String newsletterDefault() {

			return null;

		}

		public String newsletterComment() {

			return "";

		}

		public String newsletterPattern() {

			return "";

		}

		public String newsletterOriginalDbColumnName() {

			return "newsletter";

		}

		public Double score_risque;

		public Double getScore_risque() {
			return this.score_risque;
		}

		public Boolean score_risqueIsNullable() {
			return true;
		}

		public Boolean score_risqueIsKey() {
			return false;
		}

		public Integer score_risqueLength() {
			return null;
		}

		public Integer score_risquePrecision() {
			return 0;
		}

		public String score_risqueDefault() {

			return null;

		}

		public String score_risqueComment() {

			return "";

		}

		public String score_risquePattern() {

			return "";

		}

		public String score_risqueOriginalDbColumnName() {

			return "score_risque";

		}

		public String id_national;

		public String getId_national() {
			return this.id_national;
		}

		public Boolean id_nationalIsNullable() {
			return true;
		}

		public Boolean id_nationalIsKey() {
			return false;
		}

		public Integer id_nationalLength() {
			return 20;
		}

		public Integer id_nationalPrecision() {
			return 0;
		}

		public String id_nationalDefault() {

			return null;

		}

		public String id_nationalComment() {

			return "";

		}

		public String id_nationalPattern() {

			return "";

		}

		public String id_nationalOriginalDbColumnName() {

			return "id_national";

		}

		public String source;

		public String getSource() {
			return this.source;
		}

		public Boolean sourceIsNullable() {
			return true;
		}

		public Boolean sourceIsKey() {
			return false;
		}

		public Integer sourceLength() {
			return 3;
		}

		public Integer sourcePrecision() {
			return 0;
		}

		public String sourceDefault() {

			return null;

		}

		public String sourceComment() {

			return "";

		}

		public String sourcePattern() {

			return "";

		}

		public String sourceOriginalDbColumnName() {

			return "source";

		}

		public Integer numero;

		public Integer getNumero() {
			return this.numero;
		}

		public Boolean numeroIsNullable() {
			return true;
		}

		public Boolean numeroIsKey() {
			return false;
		}

		public Integer numeroLength() {
			return 11;
		}

		public Integer numeroPrecision() {
			return 0;
		}

		public String numeroDefault() {

			return null;

		}

		public String numeroComment() {

			return "";

		}

		public String numeroPattern() {

			return "";

		}

		public String numeroOriginalDbColumnName() {

			return "numero";

		}

		public String rue;

		public String getRue() {
			return this.rue;
		}

		public Boolean rueIsNullable() {
			return true;
		}

		public Boolean rueIsKey() {
			return false;
		}

		public Integer rueLength() {
			return 50;
		}

		public Integer ruePrecision() {
			return 0;
		}

		public String rueDefault() {

			return null;

		}

		public String rueComment() {

			return "";

		}

		public String ruePattern() {

			return "";

		}

		public String rueOriginalDbColumnName() {

			return "rue";

		}

		public String ville;

		public String getVille() {
			return this.ville;
		}

		public Boolean villeIsNullable() {
			return true;
		}

		public Boolean villeIsKey() {
			return false;
		}

		public Integer villeLength() {
			return 50;
		}

		public Integer villePrecision() {
			return 0;
		}

		public String villeDefault() {

			return null;

		}

		public String villeComment() {

			return "";

		}

		public String villePattern() {

			return "";

		}

		public String villeOriginalDbColumnName() {

			return "ville";

		}

		public String code_postal;

		public String getCode_postal() {
			return this.code_postal;
		}

		public Boolean code_postalIsNullable() {
			return true;
		}

		public Boolean code_postalIsKey() {
			return false;
		}

		public Integer code_postalLength() {
			return 5;
		}

		public Integer code_postalPrecision() {
			return 0;
		}

		public String code_postalDefault() {

			return null;

		}

		public String code_postalComment() {

			return "";

		}

		public String code_postalPattern() {

			return "";

		}

		public String code_postalOriginalDbColumnName() {

			return "code_postal";

		}

		public String pays;

		public String getPays() {
			return this.pays;
		}

		public Boolean paysIsNullable() {
			return true;
		}

		public Boolean paysIsKey() {
			return false;
		}

		public Integer paysLength() {
			return 30;
		}

		public Integer paysPrecision() {
			return 0;
		}

		public String paysDefault() {

			return null;

		}

		public String paysComment() {

			return "";

		}

		public String paysPattern() {

			return "";

		}

		public String paysOriginalDbColumnName() {

			return "pays";

		}

		public Double latitude;

		public Double getLatitude() {
			return this.latitude;
		}

		public Boolean latitudeIsNullable() {
			return true;
		}

		public Boolean latitudeIsKey() {
			return false;
		}

		public Integer latitudeLength() {
			return null;
		}

		public Integer latitudePrecision() {
			return 0;
		}

		public String latitudeDefault() {

			return null;

		}

		public String latitudeComment() {

			return "";

		}

		public String latitudePattern() {

			return "";

		}

		public String latitudeOriginalDbColumnName() {

			return "latitude";

		}

		public Double longitude;

		public Double getLongitude() {
			return this.longitude;
		}

		public Boolean longitudeIsNullable() {
			return true;
		}

		public Boolean longitudeIsKey() {
			return false;
		}

		public Integer longitudeLength() {
			return null;
		}

		public Integer longitudePrecision() {
			return 0;
		}

		public String longitudeDefault() {

			return null;

		}

		public String longitudeComment() {

			return "";

		}

		public String longitudePattern() {

			return "";

		}

		public String longitudeOriginalDbColumnName() {

			return "longitude";

		}

		public Boolean actif_1;

		public Boolean getActif_1() {
			return this.actif_1;
		}

		public Boolean actif_1IsNullable() {
			return true;
		}

		public Boolean actif_1IsKey() {
			return false;
		}

		public Integer actif_1Length() {
			return null;
		}

		public Integer actif_1Precision() {
			return 0;
		}

		public String actif_1Default() {

			return null;

		}

		public String actif_1Comment() {

			return "";

		}

		public String actif_1Pattern() {

			return "";

		}

		public String actif_1OriginalDbColumnName() {

			return "actif";

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private java.util.Date readDate(ObjectInputStream dis) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readDate(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.actif = null;
					} else {
						this.actif = dis.readBoolean();
					}

					this.sexe = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.salaire = null;
					} else {
						this.salaire = dis.readDouble();
					}

					this.nb_enfants = readInteger(dis);

					this.date_inscription = readDate(dis);

					this.statut_client = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.newsletter = null;
					} else {
						this.newsletter = dis.readBoolean();
					}

					length = dis.readByte();
					if (length == -1) {
						this.score_risque = null;
					} else {
						this.score_risque = dis.readDouble();
					}

					this.id_national = readString(dis);

					this.source = readString(dis);

					this.numero = readInteger(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.latitude = null;
					} else {
						this.latitude = dis.readDouble();
					}

					length = dis.readByte();
					if (length == -1) {
						this.longitude = null;
					} else {
						this.longitude = dis.readDouble();
					}

					length = dis.readByte();
					if (length == -1) {
						this.actif_1 = null;
					} else {
						this.actif_1 = dis.readBoolean();
					}

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readDate(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.actif = null;
					} else {
						this.actif = dis.readBoolean();
					}

					this.sexe = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.salaire = null;
					} else {
						this.salaire = dis.readDouble();
					}

					this.nb_enfants = readInteger(dis);

					this.date_inscription = readDate(dis);

					this.statut_client = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.newsletter = null;
					} else {
						this.newsletter = dis.readBoolean();
					}

					length = dis.readByte();
					if (length == -1) {
						this.score_risque = null;
					} else {
						this.score_risque = dis.readDouble();
					}

					this.id_national = readString(dis);

					this.source = readString(dis);

					this.numero = readInteger(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.latitude = null;
					} else {
						this.latitude = dis.readDouble();
					}

					length = dis.readByte();
					if (length == -1) {
						this.longitude = null;
					} else {
						this.longitude = dis.readDouble();
					}

					length = dis.readByte();
					if (length == -1) {
						this.actif_1 = null;
					} else {
						this.actif_1 = dis.readBoolean();
					}

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// java.util.Date

				writeDate(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// Boolean

				if (this.actif == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif);
				}

				// String

				writeString(this.sexe, dos);

				// Double

				if (this.salaire == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.salaire);
				}

				// Integer

				writeInteger(this.nb_enfants, dos);

				// java.util.Date

				writeDate(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// Boolean

				if (this.newsletter == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.newsletter);
				}

				// Double

				if (this.score_risque == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.score_risque);
				}

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

				// Integer

				writeInteger(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// Double

				if (this.latitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.latitude);
				}

				// Double

				if (this.longitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.longitude);
				}

				// Boolean

				if (this.actif_1 == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif_1);
				}

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// java.util.Date

				writeDate(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// Boolean

				if (this.actif == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif);
				}

				// String

				writeString(this.sexe, dos);

				// Double

				if (this.salaire == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.salaire);
				}

				// Integer

				writeInteger(this.nb_enfants, dos);

				// java.util.Date

				writeDate(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// Boolean

				if (this.newsletter == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.newsletter);
				}

				// Double

				if (this.score_risque == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.score_risque);
				}

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

				// Integer

				writeInteger(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// Double

				if (this.latitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.latitude);
				}

				// Double

				if (this.longitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.longitude);
				}

				// Boolean

				if (this.actif_1 == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif_1);
				}

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",date_de_naissance=" + String.valueOf(date_de_naissance));
			sb.append(",email=" + email);
			sb.append(",telephone=" + telephone);
			sb.append(",actif=" + String.valueOf(actif));
			sb.append(",sexe=" + sexe);
			sb.append(",salaire=" + String.valueOf(salaire));
			sb.append(",nb_enfants=" + String.valueOf(nb_enfants));
			sb.append(",date_inscription=" + String.valueOf(date_inscription));
			sb.append(",statut_client=" + statut_client);
			sb.append(",newsletter=" + String.valueOf(newsletter));
			sb.append(",score_risque=" + String.valueOf(score_risque));
			sb.append(",id_national=" + id_national);
			sb.append(",source=" + source);
			sb.append(",numero=" + String.valueOf(numero));
			sb.append(",rue=" + rue);
			sb.append(",ville=" + ville);
			sb.append(",code_postal=" + code_postal);
			sb.append(",pays=" + pays);
			sb.append(",latitude=" + String.valueOf(latitude));
			sb.append(",longitude=" + String.valueOf(longitude));
			sb.append(",actif_1=" + String.valueOf(actif_1));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(OUTStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class PersonnesStruct implements routines.system.IPersistableRow<PersonnesStruct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];

		public Integer id;

		public Integer getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return false;
		}

		public Integer idLength() {
			return 11;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public Boolean nomIsNullable() {
			return true;
		}

		public Boolean nomIsKey() {
			return false;
		}

		public Integer nomLength() {
			return 30;
		}

		public Integer nomPrecision() {
			return 0;
		}

		public String nomDefault() {

			return null;

		}

		public String nomComment() {

			return "";

		}

		public String nomPattern() {

			return "";

		}

		public String nomOriginalDbColumnName() {

			return "nom";

		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public Boolean prenomIsNullable() {
			return true;
		}

		public Boolean prenomIsKey() {
			return false;
		}

		public Integer prenomLength() {
			return 30;
		}

		public Integer prenomPrecision() {
			return 0;
		}

		public String prenomDefault() {

			return null;

		}

		public String prenomComment() {

			return "";

		}

		public String prenomPattern() {

			return "";

		}

		public String prenomOriginalDbColumnName() {

			return "prenom";

		}

		public java.util.Date date_de_naissance;

		public java.util.Date getDate_de_naissance() {
			return this.date_de_naissance;
		}

		public Boolean date_de_naissanceIsNullable() {
			return true;
		}

		public Boolean date_de_naissanceIsKey() {
			return false;
		}

		public Integer date_de_naissanceLength() {
			return null;
		}

		public Integer date_de_naissancePrecision() {
			return 0;
		}

		public String date_de_naissanceDefault() {

			return null;

		}

		public String date_de_naissanceComment() {

			return "";

		}

		public String date_de_naissancePattern() {

			return "dd/MM/yyyy";

		}

		public String date_de_naissanceOriginalDbColumnName() {

			return "date_de_naissance";

		}

		public String email;

		public String getEmail() {
			return this.email;
		}

		public Boolean emailIsNullable() {
			return true;
		}

		public Boolean emailIsKey() {
			return false;
		}

		public Integer emailLength() {
			return 30;
		}

		public Integer emailPrecision() {
			return 0;
		}

		public String emailDefault() {

			return null;

		}

		public String emailComment() {

			return "";

		}

		public String emailPattern() {

			return "";

		}

		public String emailOriginalDbColumnName() {

			return "email";

		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public Boolean telephoneIsNullable() {
			return true;
		}

		public Boolean telephoneIsKey() {
			return false;
		}

		public Integer telephoneLength() {
			return 10;
		}

		public Integer telephonePrecision() {
			return 0;
		}

		public String telephoneDefault() {

			return null;

		}

		public String telephoneComment() {

			return "";

		}

		public String telephonePattern() {

			return "";

		}

		public String telephoneOriginalDbColumnName() {

			return "telephone";

		}

		public Boolean actif;

		public Boolean getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		public String sexe;

		public String getSexe() {
			return this.sexe;
		}

		public Boolean sexeIsNullable() {
			return true;
		}

		public Boolean sexeIsKey() {
			return false;
		}

		public Integer sexeLength() {
			return 1;
		}

		public Integer sexePrecision() {
			return 0;
		}

		public String sexeDefault() {

			return null;

		}

		public String sexeComment() {

			return "";

		}

		public String sexePattern() {

			return "";

		}

		public String sexeOriginalDbColumnName() {

			return "sexe";

		}

		public Double salaire;

		public Double getSalaire() {
			return this.salaire;
		}

		public Boolean salaireIsNullable() {
			return true;
		}

		public Boolean salaireIsKey() {
			return false;
		}

		public Integer salaireLength() {
			return null;
		}

		public Integer salairePrecision() {
			return 0;
		}

		public String salaireDefault() {

			return null;

		}

		public String salaireComment() {

			return "";

		}

		public String salairePattern() {

			return "";

		}

		public String salaireOriginalDbColumnName() {

			return "salaire";

		}

		public Integer nb_enfants;

		public Integer getNb_enfants() {
			return this.nb_enfants;
		}

		public Boolean nb_enfantsIsNullable() {
			return true;
		}

		public Boolean nb_enfantsIsKey() {
			return false;
		}

		public Integer nb_enfantsLength() {
			return 1;
		}

		public Integer nb_enfantsPrecision() {
			return 0;
		}

		public String nb_enfantsDefault() {

			return null;

		}

		public String nb_enfantsComment() {

			return "";

		}

		public String nb_enfantsPattern() {

			return "";

		}

		public String nb_enfantsOriginalDbColumnName() {

			return "nb_enfants";

		}

		public java.util.Date date_inscription;

		public java.util.Date getDate_inscription() {
			return this.date_inscription;
		}

		public Boolean date_inscriptionIsNullable() {
			return true;
		}

		public Boolean date_inscriptionIsKey() {
			return false;
		}

		public Integer date_inscriptionLength() {
			return null;
		}

		public Integer date_inscriptionPrecision() {
			return 0;
		}

		public String date_inscriptionDefault() {

			return null;

		}

		public String date_inscriptionComment() {

			return "";

		}

		public String date_inscriptionPattern() {

			return "dd/MM/yyyy";

		}

		public String date_inscriptionOriginalDbColumnName() {

			return "date_inscription";

		}

		public String statut_client;

		public String getStatut_client() {
			return this.statut_client;
		}

		public Boolean statut_clientIsNullable() {
			return true;
		}

		public Boolean statut_clientIsKey() {
			return false;
		}

		public Integer statut_clientLength() {
			return 10;
		}

		public Integer statut_clientPrecision() {
			return 0;
		}

		public String statut_clientDefault() {

			return null;

		}

		public String statut_clientComment() {

			return "";

		}

		public String statut_clientPattern() {

			return "";

		}

		public String statut_clientOriginalDbColumnName() {

			return "statut_client";

		}

		public Boolean newsletter;

		public Boolean getNewsletter() {
			return this.newsletter;
		}

		public Boolean newsletterIsNullable() {
			return true;
		}

		public Boolean newsletterIsKey() {
			return false;
		}

		public Integer newsletterLength() {
			return null;
		}

		public Integer newsletterPrecision() {
			return 0;
		}

		public String newsletterDefault() {

			return null;

		}

		public String newsletterComment() {

			return "";

		}

		public String newsletterPattern() {

			return "";

		}

		public String newsletterOriginalDbColumnName() {

			return "newsletter";

		}

		public Double score_risque;

		public Double getScore_risque() {
			return this.score_risque;
		}

		public Boolean score_risqueIsNullable() {
			return true;
		}

		public Boolean score_risqueIsKey() {
			return false;
		}

		public Integer score_risqueLength() {
			return null;
		}

		public Integer score_risquePrecision() {
			return 0;
		}

		public String score_risqueDefault() {

			return null;

		}

		public String score_risqueComment() {

			return "";

		}

		public String score_risquePattern() {

			return "";

		}

		public String score_risqueOriginalDbColumnName() {

			return "score_risque";

		}

		public String id_national;

		public String getId_national() {
			return this.id_national;
		}

		public Boolean id_nationalIsNullable() {
			return true;
		}

		public Boolean id_nationalIsKey() {
			return false;
		}

		public Integer id_nationalLength() {
			return 20;
		}

		public Integer id_nationalPrecision() {
			return 0;
		}

		public String id_nationalDefault() {

			return null;

		}

		public String id_nationalComment() {

			return "";

		}

		public String id_nationalPattern() {

			return "";

		}

		public String id_nationalOriginalDbColumnName() {

			return "id_national";

		}

		public String source;

		public String getSource() {
			return this.source;
		}

		public Boolean sourceIsNullable() {
			return true;
		}

		public Boolean sourceIsKey() {
			return false;
		}

		public Integer sourceLength() {
			return 3;
		}

		public Integer sourcePrecision() {
			return 0;
		}

		public String sourceDefault() {

			return null;

		}

		public String sourceComment() {

			return "";

		}

		public String sourcePattern() {

			return "";

		}

		public String sourceOriginalDbColumnName() {

			return "source";

		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private java.util.Date readDate(ObjectInputStream dis) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readInteger(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readDate(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.actif = null;
					} else {
						this.actif = dis.readBoolean();
					}

					this.sexe = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.salaire = null;
					} else {
						this.salaire = dis.readDouble();
					}

					this.nb_enfants = readInteger(dis);

					this.date_inscription = readDate(dis);

					this.statut_client = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.newsletter = null;
					} else {
						this.newsletter = dis.readBoolean();
					}

					length = dis.readByte();
					if (length == -1) {
						this.score_risque = null;
					} else {
						this.score_risque = dis.readDouble();
					}

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readInteger(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readDate(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.actif = null;
					} else {
						this.actif = dis.readBoolean();
					}

					this.sexe = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.salaire = null;
					} else {
						this.salaire = dis.readDouble();
					}

					this.nb_enfants = readInteger(dis);

					this.date_inscription = readDate(dis);

					this.statut_client = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.newsletter = null;
					} else {
						this.newsletter = dis.readBoolean();
					}

					length = dis.readByte();
					if (length == -1) {
						this.score_risque = null;
					} else {
						this.score_risque = dis.readDouble();
					}

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// java.util.Date

				writeDate(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// Boolean

				if (this.actif == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif);
				}

				// String

				writeString(this.sexe, dos);

				// Double

				if (this.salaire == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.salaire);
				}

				// Integer

				writeInteger(this.nb_enfants, dos);

				// java.util.Date

				writeDate(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// Boolean

				if (this.newsletter == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.newsletter);
				}

				// Double

				if (this.score_risque == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.score_risque);
				}

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// java.util.Date

				writeDate(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// Boolean

				if (this.actif == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif);
				}

				// String

				writeString(this.sexe, dos);

				// Double

				if (this.salaire == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.salaire);
				}

				// Integer

				writeInteger(this.nb_enfants, dos);

				// java.util.Date

				writeDate(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// Boolean

				if (this.newsletter == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.newsletter);
				}

				// Double

				if (this.score_risque == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.score_risque);
				}

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",date_de_naissance=" + String.valueOf(date_de_naissance));
			sb.append(",email=" + email);
			sb.append(",telephone=" + telephone);
			sb.append(",actif=" + String.valueOf(actif));
			sb.append(",sexe=" + sexe);
			sb.append(",salaire=" + String.valueOf(salaire));
			sb.append(",nb_enfants=" + String.valueOf(nb_enfants));
			sb.append(",date_inscription=" + String.valueOf(date_inscription));
			sb.append(",statut_client=" + statut_client);
			sb.append(",newsletter=" + String.valueOf(newsletter));
			sb.append(",score_risque=" + String.valueOf(score_risque));
			sb.append(",id_national=" + id_national);
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(PersonnesStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row6Struct implements routines.system.IPersistableRow<row6Struct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];

		public Integer id;

		public Integer getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return false;
		}

		public Integer idLength() {
			return 11;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public Boolean nomIsNullable() {
			return true;
		}

		public Boolean nomIsKey() {
			return false;
		}

		public Integer nomLength() {
			return 30;
		}

		public Integer nomPrecision() {
			return 0;
		}

		public String nomDefault() {

			return null;

		}

		public String nomComment() {

			return "";

		}

		public String nomPattern() {

			return "";

		}

		public String nomOriginalDbColumnName() {

			return "nom";

		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public Boolean prenomIsNullable() {
			return true;
		}

		public Boolean prenomIsKey() {
			return false;
		}

		public Integer prenomLength() {
			return 30;
		}

		public Integer prenomPrecision() {
			return 0;
		}

		public String prenomDefault() {

			return null;

		}

		public String prenomComment() {

			return "";

		}

		public String prenomPattern() {

			return "";

		}

		public String prenomOriginalDbColumnName() {

			return "prenom";

		}

		public java.util.Date date_de_naissance;

		public java.util.Date getDate_de_naissance() {
			return this.date_de_naissance;
		}

		public Boolean date_de_naissanceIsNullable() {
			return true;
		}

		public Boolean date_de_naissanceIsKey() {
			return false;
		}

		public Integer date_de_naissanceLength() {
			return null;
		}

		public Integer date_de_naissancePrecision() {
			return 0;
		}

		public String date_de_naissanceDefault() {

			return null;

		}

		public String date_de_naissanceComment() {

			return "";

		}

		public String date_de_naissancePattern() {

			return "dd/MM/yyyy";

		}

		public String date_de_naissanceOriginalDbColumnName() {

			return "date_de_naissance";

		}

		public String email;

		public String getEmail() {
			return this.email;
		}

		public Boolean emailIsNullable() {
			return true;
		}

		public Boolean emailIsKey() {
			return false;
		}

		public Integer emailLength() {
			return 30;
		}

		public Integer emailPrecision() {
			return 0;
		}

		public String emailDefault() {

			return null;

		}

		public String emailComment() {

			return "";

		}

		public String emailPattern() {

			return "";

		}

		public String emailOriginalDbColumnName() {

			return "email";

		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public Boolean telephoneIsNullable() {
			return true;
		}

		public Boolean telephoneIsKey() {
			return false;
		}

		public Integer telephoneLength() {
			return 10;
		}

		public Integer telephonePrecision() {
			return 0;
		}

		public String telephoneDefault() {

			return null;

		}

		public String telephoneComment() {

			return "";

		}

		public String telephonePattern() {

			return "";

		}

		public String telephoneOriginalDbColumnName() {

			return "telephone";

		}

		public Boolean actif;

		public Boolean getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		public String sexe;

		public String getSexe() {
			return this.sexe;
		}

		public Boolean sexeIsNullable() {
			return true;
		}

		public Boolean sexeIsKey() {
			return false;
		}

		public Integer sexeLength() {
			return 1;
		}

		public Integer sexePrecision() {
			return 0;
		}

		public String sexeDefault() {

			return null;

		}

		public String sexeComment() {

			return "";

		}

		public String sexePattern() {

			return "";

		}

		public String sexeOriginalDbColumnName() {

			return "sexe";

		}

		public Double salaire;

		public Double getSalaire() {
			return this.salaire;
		}

		public Boolean salaireIsNullable() {
			return true;
		}

		public Boolean salaireIsKey() {
			return false;
		}

		public Integer salaireLength() {
			return null;
		}

		public Integer salairePrecision() {
			return 0;
		}

		public String salaireDefault() {

			return null;

		}

		public String salaireComment() {

			return "";

		}

		public String salairePattern() {

			return "";

		}

		public String salaireOriginalDbColumnName() {

			return "salaire";

		}

		public Integer nb_enfants;

		public Integer getNb_enfants() {
			return this.nb_enfants;
		}

		public Boolean nb_enfantsIsNullable() {
			return true;
		}

		public Boolean nb_enfantsIsKey() {
			return false;
		}

		public Integer nb_enfantsLength() {
			return 1;
		}

		public Integer nb_enfantsPrecision() {
			return 0;
		}

		public String nb_enfantsDefault() {

			return null;

		}

		public String nb_enfantsComment() {

			return "";

		}

		public String nb_enfantsPattern() {

			return "";

		}

		public String nb_enfantsOriginalDbColumnName() {

			return "nb_enfants";

		}

		public java.util.Date date_inscription;

		public java.util.Date getDate_inscription() {
			return this.date_inscription;
		}

		public Boolean date_inscriptionIsNullable() {
			return true;
		}

		public Boolean date_inscriptionIsKey() {
			return false;
		}

		public Integer date_inscriptionLength() {
			return null;
		}

		public Integer date_inscriptionPrecision() {
			return 0;
		}

		public String date_inscriptionDefault() {

			return null;

		}

		public String date_inscriptionComment() {

			return "";

		}

		public String date_inscriptionPattern() {

			return "dd/MM/yyyy";

		}

		public String date_inscriptionOriginalDbColumnName() {

			return "date_inscription";

		}

		public String statut_client;

		public String getStatut_client() {
			return this.statut_client;
		}

		public Boolean statut_clientIsNullable() {
			return true;
		}

		public Boolean statut_clientIsKey() {
			return false;
		}

		public Integer statut_clientLength() {
			return 10;
		}

		public Integer statut_clientPrecision() {
			return 0;
		}

		public String statut_clientDefault() {

			return null;

		}

		public String statut_clientComment() {

			return "";

		}

		public String statut_clientPattern() {

			return "";

		}

		public String statut_clientOriginalDbColumnName() {

			return "statut_client";

		}

		public Boolean newsletter;

		public Boolean getNewsletter() {
			return this.newsletter;
		}

		public Boolean newsletterIsNullable() {
			return true;
		}

		public Boolean newsletterIsKey() {
			return false;
		}

		public Integer newsletterLength() {
			return null;
		}

		public Integer newsletterPrecision() {
			return 0;
		}

		public String newsletterDefault() {

			return null;

		}

		public String newsletterComment() {

			return "";

		}

		public String newsletterPattern() {

			return "";

		}

		public String newsletterOriginalDbColumnName() {

			return "newsletter";

		}

		public Double score_risque;

		public Double getScore_risque() {
			return this.score_risque;
		}

		public Boolean score_risqueIsNullable() {
			return true;
		}

		public Boolean score_risqueIsKey() {
			return false;
		}

		public Integer score_risqueLength() {
			return null;
		}

		public Integer score_risquePrecision() {
			return 0;
		}

		public String score_risqueDefault() {

			return null;

		}

		public String score_risqueComment() {

			return "";

		}

		public String score_risquePattern() {

			return "";

		}

		public String score_risqueOriginalDbColumnName() {

			return "score_risque";

		}

		public String id_national;

		public String getId_national() {
			return this.id_national;
		}

		public Boolean id_nationalIsNullable() {
			return true;
		}

		public Boolean id_nationalIsKey() {
			return false;
		}

		public Integer id_nationalLength() {
			return 20;
		}

		public Integer id_nationalPrecision() {
			return 0;
		}

		public String id_nationalDefault() {

			return null;

		}

		public String id_nationalComment() {

			return "";

		}

		public String id_nationalPattern() {

			return "";

		}

		public String id_nationalOriginalDbColumnName() {

			return "id_national";

		}

		public String source;

		public String getSource() {
			return this.source;
		}

		public Boolean sourceIsNullable() {
			return true;
		}

		public Boolean sourceIsKey() {
			return false;
		}

		public Integer sourceLength() {
			return 3;
		}

		public Integer sourcePrecision() {
			return 0;
		}

		public String sourceDefault() {

			return null;

		}

		public String sourceComment() {

			return "";

		}

		public String sourcePattern() {

			return "";

		}

		public String sourceOriginalDbColumnName() {

			return "source";

		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private java.util.Date readDate(ObjectInputStream dis) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readInteger(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readDate(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.actif = null;
					} else {
						this.actif = dis.readBoolean();
					}

					this.sexe = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.salaire = null;
					} else {
						this.salaire = dis.readDouble();
					}

					this.nb_enfants = readInteger(dis);

					this.date_inscription = readDate(dis);

					this.statut_client = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.newsletter = null;
					} else {
						this.newsletter = dis.readBoolean();
					}

					length = dis.readByte();
					if (length == -1) {
						this.score_risque = null;
					} else {
						this.score_risque = dis.readDouble();
					}

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readInteger(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readDate(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.actif = null;
					} else {
						this.actif = dis.readBoolean();
					}

					this.sexe = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.salaire = null;
					} else {
						this.salaire = dis.readDouble();
					}

					this.nb_enfants = readInteger(dis);

					this.date_inscription = readDate(dis);

					this.statut_client = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.newsletter = null;
					} else {
						this.newsletter = dis.readBoolean();
					}

					length = dis.readByte();
					if (length == -1) {
						this.score_risque = null;
					} else {
						this.score_risque = dis.readDouble();
					}

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// java.util.Date

				writeDate(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// Boolean

				if (this.actif == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif);
				}

				// String

				writeString(this.sexe, dos);

				// Double

				if (this.salaire == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.salaire);
				}

				// Integer

				writeInteger(this.nb_enfants, dos);

				// java.util.Date

				writeDate(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// Boolean

				if (this.newsletter == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.newsletter);
				}

				// Double

				if (this.score_risque == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.score_risque);
				}

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// java.util.Date

				writeDate(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// Boolean

				if (this.actif == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif);
				}

				// String

				writeString(this.sexe, dos);

				// Double

				if (this.salaire == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.salaire);
				}

				// Integer

				writeInteger(this.nb_enfants, dos);

				// java.util.Date

				writeDate(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// Boolean

				if (this.newsletter == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.newsletter);
				}

				// Double

				if (this.score_risque == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.score_risque);
				}

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",date_de_naissance=" + String.valueOf(date_de_naissance));
			sb.append(",email=" + email);
			sb.append(",telephone=" + telephone);
			sb.append(",actif=" + String.valueOf(actif));
			sb.append(",sexe=" + sexe);
			sb.append(",salaire=" + String.valueOf(salaire));
			sb.append(",nb_enfants=" + String.valueOf(nb_enfants));
			sb.append(",date_inscription=" + String.valueOf(date_inscription));
			sb.append(",statut_client=" + statut_client);
			sb.append(",newsletter=" + String.valueOf(newsletter));
			sb.append(",score_risque=" + String.valueOf(score_risque));
			sb.append(",id_national=" + id_national);
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row6Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row5Struct implements routines.system.IPersistableRow<row5Struct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];

		public String id;

		public String getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return false;
		}

		public Integer idLength() {
			return null;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public Boolean nomIsNullable() {
			return true;
		}

		public Boolean nomIsKey() {
			return false;
		}

		public Integer nomLength() {
			return null;
		}

		public Integer nomPrecision() {
			return 0;
		}

		public String nomDefault() {

			return null;

		}

		public String nomComment() {

			return "";

		}

		public String nomPattern() {

			return "";

		}

		public String nomOriginalDbColumnName() {

			return "nom";

		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public Boolean prenomIsNullable() {
			return true;
		}

		public Boolean prenomIsKey() {
			return false;
		}

		public Integer prenomLength() {
			return null;
		}

		public Integer prenomPrecision() {
			return 0;
		}

		public String prenomDefault() {

			return null;

		}

		public String prenomComment() {

			return "";

		}

		public String prenomPattern() {

			return "";

		}

		public String prenomOriginalDbColumnName() {

			return "prenom";

		}

		public String date_de_naissance;

		public String getDate_de_naissance() {
			return this.date_de_naissance;
		}

		public Boolean date_de_naissanceIsNullable() {
			return true;
		}

		public Boolean date_de_naissanceIsKey() {
			return false;
		}

		public Integer date_de_naissanceLength() {
			return null;
		}

		public Integer date_de_naissancePrecision() {
			return 0;
		}

		public String date_de_naissanceDefault() {

			return null;

		}

		public String date_de_naissanceComment() {

			return "";

		}

		public String date_de_naissancePattern() {

			return "dd/MM/yyyy";

		}

		public String date_de_naissanceOriginalDbColumnName() {

			return "date_de_naissance";

		}

		public String email;

		public String getEmail() {
			return this.email;
		}

		public Boolean emailIsNullable() {
			return true;
		}

		public Boolean emailIsKey() {
			return false;
		}

		public Integer emailLength() {
			return null;
		}

		public Integer emailPrecision() {
			return 0;
		}

		public String emailDefault() {

			return null;

		}

		public String emailComment() {

			return "";

		}

		public String emailPattern() {

			return "";

		}

		public String emailOriginalDbColumnName() {

			return "email";

		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public Boolean telephoneIsNullable() {
			return true;
		}

		public Boolean telephoneIsKey() {
			return false;
		}

		public Integer telephoneLength() {
			return null;
		}

		public Integer telephonePrecision() {
			return 0;
		}

		public String telephoneDefault() {

			return null;

		}

		public String telephoneComment() {

			return "";

		}

		public String telephonePattern() {

			return "";

		}

		public String telephoneOriginalDbColumnName() {

			return "telephone";

		}

		public String actif;

		public String getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		public String sexe;

		public String getSexe() {
			return this.sexe;
		}

		public Boolean sexeIsNullable() {
			return true;
		}

		public Boolean sexeIsKey() {
			return false;
		}

		public Integer sexeLength() {
			return null;
		}

		public Integer sexePrecision() {
			return 0;
		}

		public String sexeDefault() {

			return null;

		}

		public String sexeComment() {

			return "";

		}

		public String sexePattern() {

			return "";

		}

		public String sexeOriginalDbColumnName() {

			return "sexe";

		}

		public String salaire;

		public String getSalaire() {
			return this.salaire;
		}

		public Boolean salaireIsNullable() {
			return true;
		}

		public Boolean salaireIsKey() {
			return false;
		}

		public Integer salaireLength() {
			return null;
		}

		public Integer salairePrecision() {
			return 0;
		}

		public String salaireDefault() {

			return null;

		}

		public String salaireComment() {

			return "";

		}

		public String salairePattern() {

			return "";

		}

		public String salaireOriginalDbColumnName() {

			return "salaire";

		}

		public String nb_enfants;

		public String getNb_enfants() {
			return this.nb_enfants;
		}

		public Boolean nb_enfantsIsNullable() {
			return true;
		}

		public Boolean nb_enfantsIsKey() {
			return false;
		}

		public Integer nb_enfantsLength() {
			return null;
		}

		public Integer nb_enfantsPrecision() {
			return 0;
		}

		public String nb_enfantsDefault() {

			return null;

		}

		public String nb_enfantsComment() {

			return "";

		}

		public String nb_enfantsPattern() {

			return "";

		}

		public String nb_enfantsOriginalDbColumnName() {

			return "nb_enfants";

		}

		public String date_inscription;

		public String getDate_inscription() {
			return this.date_inscription;
		}

		public Boolean date_inscriptionIsNullable() {
			return true;
		}

		public Boolean date_inscriptionIsKey() {
			return false;
		}

		public Integer date_inscriptionLength() {
			return null;
		}

		public Integer date_inscriptionPrecision() {
			return 0;
		}

		public String date_inscriptionDefault() {

			return null;

		}

		public String date_inscriptionComment() {

			return "";

		}

		public String date_inscriptionPattern() {

			return "dd/MM/yyyy";

		}

		public String date_inscriptionOriginalDbColumnName() {

			return "date_inscription";

		}

		public String statut_client;

		public String getStatut_client() {
			return this.statut_client;
		}

		public Boolean statut_clientIsNullable() {
			return true;
		}

		public Boolean statut_clientIsKey() {
			return false;
		}

		public Integer statut_clientLength() {
			return null;
		}

		public Integer statut_clientPrecision() {
			return 0;
		}

		public String statut_clientDefault() {

			return null;

		}

		public String statut_clientComment() {

			return "";

		}

		public String statut_clientPattern() {

			return "";

		}

		public String statut_clientOriginalDbColumnName() {

			return "statut_client";

		}

		public String newsletter;

		public String getNewsletter() {
			return this.newsletter;
		}

		public Boolean newsletterIsNullable() {
			return true;
		}

		public Boolean newsletterIsKey() {
			return false;
		}

		public Integer newsletterLength() {
			return null;
		}

		public Integer newsletterPrecision() {
			return 0;
		}

		public String newsletterDefault() {

			return null;

		}

		public String newsletterComment() {

			return "";

		}

		public String newsletterPattern() {

			return "";

		}

		public String newsletterOriginalDbColumnName() {

			return "newsletter";

		}

		public String score_risque;

		public String getScore_risque() {
			return this.score_risque;
		}

		public Boolean score_risqueIsNullable() {
			return true;
		}

		public Boolean score_risqueIsKey() {
			return false;
		}

		public Integer score_risqueLength() {
			return null;
		}

		public Integer score_risquePrecision() {
			return 0;
		}

		public String score_risqueDefault() {

			return null;

		}

		public String score_risqueComment() {

			return "";

		}

		public String score_risquePattern() {

			return "";

		}

		public String score_risqueOriginalDbColumnName() {

			return "score_risque";

		}

		public String id_national;

		public String getId_national() {
			return this.id_national;
		}

		public Boolean id_nationalIsNullable() {
			return true;
		}

		public Boolean id_nationalIsKey() {
			return false;
		}

		public Integer id_nationalLength() {
			return null;
		}

		public Integer id_nationalPrecision() {
			return 0;
		}

		public String id_nationalDefault() {

			return null;

		}

		public String id_nationalComment() {

			return "";

		}

		public String id_nationalPattern() {

			return "";

		}

		public String id_nationalOriginalDbColumnName() {

			return "id_national";

		}

		public String source;

		public String getSource() {
			return this.source;
		}

		public Boolean sourceIsNullable() {
			return true;
		}

		public Boolean sourceIsKey() {
			return false;
		}

		public Integer sourceLength() {
			return null;
		}

		public Integer sourcePrecision() {
			return 0;
		}

		public String sourceDefault() {

			return null;

		}

		public String sourceComment() {

			return "";

		}

		public String sourcePattern() {

			return "";

		}

		public String sourceOriginalDbColumnName() {

			return "source";

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readString(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					this.actif = readString(dis);

					this.sexe = readString(dis);

					this.salaire = readString(dis);

					this.nb_enfants = readString(dis);

					this.date_inscription = readString(dis);

					this.statut_client = readString(dis);

					this.newsletter = readString(dis);

					this.score_risque = readString(dis);

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readString(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					this.actif = readString(dis);

					this.sexe = readString(dis);

					this.salaire = readString(dis);

					this.nb_enfants = readString(dis);

					this.date_inscription = readString(dis);

					this.statut_client = readString(dis);

					this.newsletter = readString(dis);

					this.score_risque = readString(dis);

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.actif, dos);

				// String

				writeString(this.sexe, dos);

				// String

				writeString(this.salaire, dos);

				// String

				writeString(this.nb_enfants, dos);

				// String

				writeString(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// String

				writeString(this.newsletter, dos);

				// String

				writeString(this.score_risque, dos);

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.actif, dos);

				// String

				writeString(this.sexe, dos);

				// String

				writeString(this.salaire, dos);

				// String

				writeString(this.nb_enfants, dos);

				// String

				writeString(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// String

				writeString(this.newsletter, dos);

				// String

				writeString(this.score_risque, dos);

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + id);
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",date_de_naissance=" + date_de_naissance);
			sb.append(",email=" + email);
			sb.append(",telephone=" + telephone);
			sb.append(",actif=" + actif);
			sb.append(",sexe=" + sexe);
			sb.append(",salaire=" + salaire);
			sb.append(",nb_enfants=" + nb_enfants);
			sb.append(",date_inscription=" + date_inscription);
			sb.append(",statut_client=" + statut_client);
			sb.append(",newsletter=" + newsletter);
			sb.append(",score_risque=" + score_risque);
			sb.append(",id_national=" + id_national);
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row5Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row3Struct implements routines.system.IPersistableRow<row3Struct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];

		public String id;

		public String getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return false;
		}

		public Integer idLength() {
			return null;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public Boolean nomIsNullable() {
			return true;
		}

		public Boolean nomIsKey() {
			return false;
		}

		public Integer nomLength() {
			return null;
		}

		public Integer nomPrecision() {
			return 0;
		}

		public String nomDefault() {

			return null;

		}

		public String nomComment() {

			return "";

		}

		public String nomPattern() {

			return "";

		}

		public String nomOriginalDbColumnName() {

			return "nom";

		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public Boolean prenomIsNullable() {
			return true;
		}

		public Boolean prenomIsKey() {
			return false;
		}

		public Integer prenomLength() {
			return null;
		}

		public Integer prenomPrecision() {
			return 0;
		}

		public String prenomDefault() {

			return null;

		}

		public String prenomComment() {

			return "";

		}

		public String prenomPattern() {

			return "";

		}

		public String prenomOriginalDbColumnName() {

			return "prenom";

		}

		public String date_de_naissance;

		public String getDate_de_naissance() {
			return this.date_de_naissance;
		}

		public Boolean date_de_naissanceIsNullable() {
			return true;
		}

		public Boolean date_de_naissanceIsKey() {
			return false;
		}

		public Integer date_de_naissanceLength() {
			return null;
		}

		public Integer date_de_naissancePrecision() {
			return 0;
		}

		public String date_de_naissanceDefault() {

			return null;

		}

		public String date_de_naissanceComment() {

			return "";

		}

		public String date_de_naissancePattern() {

			return "dd/MM/yyyy";

		}

		public String date_de_naissanceOriginalDbColumnName() {

			return "date_de_naissance";

		}

		public String email;

		public String getEmail() {
			return this.email;
		}

		public Boolean emailIsNullable() {
			return true;
		}

		public Boolean emailIsKey() {
			return false;
		}

		public Integer emailLength() {
			return null;
		}

		public Integer emailPrecision() {
			return 0;
		}

		public String emailDefault() {

			return null;

		}

		public String emailComment() {

			return "";

		}

		public String emailPattern() {

			return "";

		}

		public String emailOriginalDbColumnName() {

			return "email";

		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public Boolean telephoneIsNullable() {
			return true;
		}

		public Boolean telephoneIsKey() {
			return false;
		}

		public Integer telephoneLength() {
			return null;
		}

		public Integer telephonePrecision() {
			return 0;
		}

		public String telephoneDefault() {

			return null;

		}

		public String telephoneComment() {

			return "";

		}

		public String telephonePattern() {

			return "";

		}

		public String telephoneOriginalDbColumnName() {

			return "telephone";

		}

		public String actif;

		public String getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		public String sexe;

		public String getSexe() {
			return this.sexe;
		}

		public Boolean sexeIsNullable() {
			return true;
		}

		public Boolean sexeIsKey() {
			return false;
		}

		public Integer sexeLength() {
			return null;
		}

		public Integer sexePrecision() {
			return 0;
		}

		public String sexeDefault() {

			return null;

		}

		public String sexeComment() {

			return "";

		}

		public String sexePattern() {

			return "";

		}

		public String sexeOriginalDbColumnName() {

			return "sexe";

		}

		public String salaire;

		public String getSalaire() {
			return this.salaire;
		}

		public Boolean salaireIsNullable() {
			return true;
		}

		public Boolean salaireIsKey() {
			return false;
		}

		public Integer salaireLength() {
			return null;
		}

		public Integer salairePrecision() {
			return 0;
		}

		public String salaireDefault() {

			return null;

		}

		public String salaireComment() {

			return "";

		}

		public String salairePattern() {

			return "";

		}

		public String salaireOriginalDbColumnName() {

			return "salaire";

		}

		public String nb_enfants;

		public String getNb_enfants() {
			return this.nb_enfants;
		}

		public Boolean nb_enfantsIsNullable() {
			return true;
		}

		public Boolean nb_enfantsIsKey() {
			return false;
		}

		public Integer nb_enfantsLength() {
			return null;
		}

		public Integer nb_enfantsPrecision() {
			return 0;
		}

		public String nb_enfantsDefault() {

			return null;

		}

		public String nb_enfantsComment() {

			return "";

		}

		public String nb_enfantsPattern() {

			return "";

		}

		public String nb_enfantsOriginalDbColumnName() {

			return "nb_enfants";

		}

		public String date_inscription;

		public String getDate_inscription() {
			return this.date_inscription;
		}

		public Boolean date_inscriptionIsNullable() {
			return true;
		}

		public Boolean date_inscriptionIsKey() {
			return false;
		}

		public Integer date_inscriptionLength() {
			return null;
		}

		public Integer date_inscriptionPrecision() {
			return 0;
		}

		public String date_inscriptionDefault() {

			return null;

		}

		public String date_inscriptionComment() {

			return "";

		}

		public String date_inscriptionPattern() {

			return "dd/MM/yyyy";

		}

		public String date_inscriptionOriginalDbColumnName() {

			return "date_inscription";

		}

		public String statut_client;

		public String getStatut_client() {
			return this.statut_client;
		}

		public Boolean statut_clientIsNullable() {
			return true;
		}

		public Boolean statut_clientIsKey() {
			return false;
		}

		public Integer statut_clientLength() {
			return null;
		}

		public Integer statut_clientPrecision() {
			return 0;
		}

		public String statut_clientDefault() {

			return null;

		}

		public String statut_clientComment() {

			return "";

		}

		public String statut_clientPattern() {

			return "";

		}

		public String statut_clientOriginalDbColumnName() {

			return "statut_client";

		}

		public String newsletter;

		public String getNewsletter() {
			return this.newsletter;
		}

		public Boolean newsletterIsNullable() {
			return true;
		}

		public Boolean newsletterIsKey() {
			return false;
		}

		public Integer newsletterLength() {
			return null;
		}

		public Integer newsletterPrecision() {
			return 0;
		}

		public String newsletterDefault() {

			return null;

		}

		public String newsletterComment() {

			return "";

		}

		public String newsletterPattern() {

			return "";

		}

		public String newsletterOriginalDbColumnName() {

			return "newsletter";

		}

		public String score_risque;

		public String getScore_risque() {
			return this.score_risque;
		}

		public Boolean score_risqueIsNullable() {
			return true;
		}

		public Boolean score_risqueIsKey() {
			return false;
		}

		public Integer score_risqueLength() {
			return null;
		}

		public Integer score_risquePrecision() {
			return 0;
		}

		public String score_risqueDefault() {

			return null;

		}

		public String score_risqueComment() {

			return "";

		}

		public String score_risquePattern() {

			return "";

		}

		public String score_risqueOriginalDbColumnName() {

			return "score_risque";

		}

		public String id_national;

		public String getId_national() {
			return this.id_national;
		}

		public Boolean id_nationalIsNullable() {
			return true;
		}

		public Boolean id_nationalIsKey() {
			return false;
		}

		public Integer id_nationalLength() {
			return null;
		}

		public Integer id_nationalPrecision() {
			return 0;
		}

		public String id_nationalDefault() {

			return null;

		}

		public String id_nationalComment() {

			return "";

		}

		public String id_nationalPattern() {

			return "";

		}

		public String id_nationalOriginalDbColumnName() {

			return "id_national";

		}

		public String source;

		public String getSource() {
			return this.source;
		}

		public Boolean sourceIsNullable() {
			return true;
		}

		public Boolean sourceIsKey() {
			return false;
		}

		public Integer sourceLength() {
			return null;
		}

		public Integer sourcePrecision() {
			return 0;
		}

		public String sourceDefault() {

			return null;

		}

		public String sourceComment() {

			return "";

		}

		public String sourcePattern() {

			return "";

		}

		public String sourceOriginalDbColumnName() {

			return "source";

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readString(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					this.actif = readString(dis);

					this.sexe = readString(dis);

					this.salaire = readString(dis);

					this.nb_enfants = readString(dis);

					this.date_inscription = readString(dis);

					this.statut_client = readString(dis);

					this.newsletter = readString(dis);

					this.score_risque = readString(dis);

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readString(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					this.actif = readString(dis);

					this.sexe = readString(dis);

					this.salaire = readString(dis);

					this.nb_enfants = readString(dis);

					this.date_inscription = readString(dis);

					this.statut_client = readString(dis);

					this.newsletter = readString(dis);

					this.score_risque = readString(dis);

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.actif, dos);

				// String

				writeString(this.sexe, dos);

				// String

				writeString(this.salaire, dos);

				// String

				writeString(this.nb_enfants, dos);

				// String

				writeString(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// String

				writeString(this.newsletter, dos);

				// String

				writeString(this.score_risque, dos);

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.actif, dos);

				// String

				writeString(this.sexe, dos);

				// String

				writeString(this.salaire, dos);

				// String

				writeString(this.nb_enfants, dos);

				// String

				writeString(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// String

				writeString(this.newsletter, dos);

				// String

				writeString(this.score_risque, dos);

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + id);
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",date_de_naissance=" + date_de_naissance);
			sb.append(",email=" + email);
			sb.append(",telephone=" + telephone);
			sb.append(",actif=" + actif);
			sb.append(",sexe=" + sexe);
			sb.append(",salaire=" + salaire);
			sb.append(",nb_enfants=" + nb_enfants);
			sb.append(",date_inscription=" + date_inscription);
			sb.append(",statut_client=" + statut_client);
			sb.append(",newsletter=" + newsletter);
			sb.append(",score_risque=" + score_risque);
			sb.append(",id_national=" + id_national);
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row3Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row1Struct implements routines.system.IPersistableRow<row1Struct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];

		public String id;

		public String getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return false;
		}

		public Integer idLength() {
			return null;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public Boolean nomIsNullable() {
			return true;
		}

		public Boolean nomIsKey() {
			return false;
		}

		public Integer nomLength() {
			return null;
		}

		public Integer nomPrecision() {
			return 0;
		}

		public String nomDefault() {

			return null;

		}

		public String nomComment() {

			return "";

		}

		public String nomPattern() {

			return "";

		}

		public String nomOriginalDbColumnName() {

			return "nom";

		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public Boolean prenomIsNullable() {
			return true;
		}

		public Boolean prenomIsKey() {
			return false;
		}

		public Integer prenomLength() {
			return null;
		}

		public Integer prenomPrecision() {
			return 0;
		}

		public String prenomDefault() {

			return null;

		}

		public String prenomComment() {

			return "";

		}

		public String prenomPattern() {

			return "";

		}

		public String prenomOriginalDbColumnName() {

			return "prenom";

		}

		public String date_de_naissance;

		public String getDate_de_naissance() {
			return this.date_de_naissance;
		}

		public Boolean date_de_naissanceIsNullable() {
			return true;
		}

		public Boolean date_de_naissanceIsKey() {
			return false;
		}

		public Integer date_de_naissanceLength() {
			return null;
		}

		public Integer date_de_naissancePrecision() {
			return 0;
		}

		public String date_de_naissanceDefault() {

			return null;

		}

		public String date_de_naissanceComment() {

			return "";

		}

		public String date_de_naissancePattern() {

			return "dd/MM/yyyy";

		}

		public String date_de_naissanceOriginalDbColumnName() {

			return "date_de_naissance";

		}

		public String email;

		public String getEmail() {
			return this.email;
		}

		public Boolean emailIsNullable() {
			return true;
		}

		public Boolean emailIsKey() {
			return false;
		}

		public Integer emailLength() {
			return null;
		}

		public Integer emailPrecision() {
			return 0;
		}

		public String emailDefault() {

			return null;

		}

		public String emailComment() {

			return "";

		}

		public String emailPattern() {

			return "";

		}

		public String emailOriginalDbColumnName() {

			return "email";

		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public Boolean telephoneIsNullable() {
			return true;
		}

		public Boolean telephoneIsKey() {
			return false;
		}

		public Integer telephoneLength() {
			return null;
		}

		public Integer telephonePrecision() {
			return 0;
		}

		public String telephoneDefault() {

			return null;

		}

		public String telephoneComment() {

			return "";

		}

		public String telephonePattern() {

			return "";

		}

		public String telephoneOriginalDbColumnName() {

			return "telephone";

		}

		public String actif;

		public String getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		public String sexe;

		public String getSexe() {
			return this.sexe;
		}

		public Boolean sexeIsNullable() {
			return true;
		}

		public Boolean sexeIsKey() {
			return false;
		}

		public Integer sexeLength() {
			return null;
		}

		public Integer sexePrecision() {
			return 0;
		}

		public String sexeDefault() {

			return null;

		}

		public String sexeComment() {

			return "";

		}

		public String sexePattern() {

			return "";

		}

		public String sexeOriginalDbColumnName() {

			return "sexe";

		}

		public String salaire;

		public String getSalaire() {
			return this.salaire;
		}

		public Boolean salaireIsNullable() {
			return true;
		}

		public Boolean salaireIsKey() {
			return false;
		}

		public Integer salaireLength() {
			return null;
		}

		public Integer salairePrecision() {
			return 0;
		}

		public String salaireDefault() {

			return null;

		}

		public String salaireComment() {

			return "";

		}

		public String salairePattern() {

			return "";

		}

		public String salaireOriginalDbColumnName() {

			return "salaire";

		}

		public String nb_enfants;

		public String getNb_enfants() {
			return this.nb_enfants;
		}

		public Boolean nb_enfantsIsNullable() {
			return true;
		}

		public Boolean nb_enfantsIsKey() {
			return false;
		}

		public Integer nb_enfantsLength() {
			return null;
		}

		public Integer nb_enfantsPrecision() {
			return 0;
		}

		public String nb_enfantsDefault() {

			return null;

		}

		public String nb_enfantsComment() {

			return "";

		}

		public String nb_enfantsPattern() {

			return "";

		}

		public String nb_enfantsOriginalDbColumnName() {

			return "nb_enfants";

		}

		public String date_inscription;

		public String getDate_inscription() {
			return this.date_inscription;
		}

		public Boolean date_inscriptionIsNullable() {
			return true;
		}

		public Boolean date_inscriptionIsKey() {
			return false;
		}

		public Integer date_inscriptionLength() {
			return null;
		}

		public Integer date_inscriptionPrecision() {
			return 0;
		}

		public String date_inscriptionDefault() {

			return null;

		}

		public String date_inscriptionComment() {

			return "";

		}

		public String date_inscriptionPattern() {

			return "dd/MM/yyyy";

		}

		public String date_inscriptionOriginalDbColumnName() {

			return "date_inscription";

		}

		public String statut_client;

		public String getStatut_client() {
			return this.statut_client;
		}

		public Boolean statut_clientIsNullable() {
			return true;
		}

		public Boolean statut_clientIsKey() {
			return false;
		}

		public Integer statut_clientLength() {
			return null;
		}

		public Integer statut_clientPrecision() {
			return 0;
		}

		public String statut_clientDefault() {

			return null;

		}

		public String statut_clientComment() {

			return "";

		}

		public String statut_clientPattern() {

			return "";

		}

		public String statut_clientOriginalDbColumnName() {

			return "statut_client";

		}

		public String newsletter;

		public String getNewsletter() {
			return this.newsletter;
		}

		public Boolean newsletterIsNullable() {
			return true;
		}

		public Boolean newsletterIsKey() {
			return false;
		}

		public Integer newsletterLength() {
			return null;
		}

		public Integer newsletterPrecision() {
			return 0;
		}

		public String newsletterDefault() {

			return null;

		}

		public String newsletterComment() {

			return "";

		}

		public String newsletterPattern() {

			return "";

		}

		public String newsletterOriginalDbColumnName() {

			return "newsletter";

		}

		public String score_risque;

		public String getScore_risque() {
			return this.score_risque;
		}

		public Boolean score_risqueIsNullable() {
			return true;
		}

		public Boolean score_risqueIsKey() {
			return false;
		}

		public Integer score_risqueLength() {
			return null;
		}

		public Integer score_risquePrecision() {
			return 0;
		}

		public String score_risqueDefault() {

			return null;

		}

		public String score_risqueComment() {

			return "";

		}

		public String score_risquePattern() {

			return "";

		}

		public String score_risqueOriginalDbColumnName() {

			return "score_risque";

		}

		public String id_national;

		public String getId_national() {
			return this.id_national;
		}

		public Boolean id_nationalIsNullable() {
			return true;
		}

		public Boolean id_nationalIsKey() {
			return false;
		}

		public Integer id_nationalLength() {
			return null;
		}

		public Integer id_nationalPrecision() {
			return 0;
		}

		public String id_nationalDefault() {

			return null;

		}

		public String id_nationalComment() {

			return "";

		}

		public String id_nationalPattern() {

			return "";

		}

		public String id_nationalOriginalDbColumnName() {

			return "id_national";

		}

		public String source;

		public String getSource() {
			return this.source;
		}

		public Boolean sourceIsNullable() {
			return true;
		}

		public Boolean sourceIsKey() {
			return false;
		}

		public Integer sourceLength() {
			return null;
		}

		public Integer sourcePrecision() {
			return 0;
		}

		public String sourceDefault() {

			return null;

		}

		public String sourceComment() {

			return "";

		}

		public String sourcePattern() {

			return "";

		}

		public String sourceOriginalDbColumnName() {

			return "source";

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readString(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					this.actif = readString(dis);

					this.sexe = readString(dis);

					this.salaire = readString(dis);

					this.nb_enfants = readString(dis);

					this.date_inscription = readString(dis);

					this.statut_client = readString(dis);

					this.newsletter = readString(dis);

					this.score_risque = readString(dis);

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readString(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					this.actif = readString(dis);

					this.sexe = readString(dis);

					this.salaire = readString(dis);

					this.nb_enfants = readString(dis);

					this.date_inscription = readString(dis);

					this.statut_client = readString(dis);

					this.newsletter = readString(dis);

					this.score_risque = readString(dis);

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.actif, dos);

				// String

				writeString(this.sexe, dos);

				// String

				writeString(this.salaire, dos);

				// String

				writeString(this.nb_enfants, dos);

				// String

				writeString(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// String

				writeString(this.newsletter, dos);

				// String

				writeString(this.score_risque, dos);

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.actif, dos);

				// String

				writeString(this.sexe, dos);

				// String

				writeString(this.salaire, dos);

				// String

				writeString(this.nb_enfants, dos);

				// String

				writeString(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// String

				writeString(this.newsletter, dos);

				// String

				writeString(this.score_risque, dos);

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + id);
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",date_de_naissance=" + date_de_naissance);
			sb.append(",email=" + email);
			sb.append(",telephone=" + telephone);
			sb.append(",actif=" + actif);
			sb.append(",sexe=" + sexe);
			sb.append(",salaire=" + salaire);
			sb.append(",nb_enfants=" + nb_enfants);
			sb.append(",date_inscription=" + date_inscription);
			sb.append(",statut_client=" + statut_client);
			sb.append(",newsletter=" + newsletter);
			sb.append(",score_risque=" + score_risque);
			sb.append(",id_national=" + id_national);
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row1Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class after_tFileInputDelimited_1Struct
			implements routines.system.IPersistableRow<after_tFileInputDelimited_1Struct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];

		public String id;

		public String getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return false;
		}

		public Integer idLength() {
			return null;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public Boolean nomIsNullable() {
			return true;
		}

		public Boolean nomIsKey() {
			return false;
		}

		public Integer nomLength() {
			return null;
		}

		public Integer nomPrecision() {
			return 0;
		}

		public String nomDefault() {

			return null;

		}

		public String nomComment() {

			return "";

		}

		public String nomPattern() {

			return "";

		}

		public String nomOriginalDbColumnName() {

			return "nom";

		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public Boolean prenomIsNullable() {
			return true;
		}

		public Boolean prenomIsKey() {
			return false;
		}

		public Integer prenomLength() {
			return null;
		}

		public Integer prenomPrecision() {
			return 0;
		}

		public String prenomDefault() {

			return null;

		}

		public String prenomComment() {

			return "";

		}

		public String prenomPattern() {

			return "";

		}

		public String prenomOriginalDbColumnName() {

			return "prenom";

		}

		public String date_de_naissance;

		public String getDate_de_naissance() {
			return this.date_de_naissance;
		}

		public Boolean date_de_naissanceIsNullable() {
			return true;
		}

		public Boolean date_de_naissanceIsKey() {
			return false;
		}

		public Integer date_de_naissanceLength() {
			return null;
		}

		public Integer date_de_naissancePrecision() {
			return 0;
		}

		public String date_de_naissanceDefault() {

			return null;

		}

		public String date_de_naissanceComment() {

			return "";

		}

		public String date_de_naissancePattern() {

			return "dd/MM/yyyy";

		}

		public String date_de_naissanceOriginalDbColumnName() {

			return "date_de_naissance";

		}

		public String email;

		public String getEmail() {
			return this.email;
		}

		public Boolean emailIsNullable() {
			return true;
		}

		public Boolean emailIsKey() {
			return false;
		}

		public Integer emailLength() {
			return null;
		}

		public Integer emailPrecision() {
			return 0;
		}

		public String emailDefault() {

			return null;

		}

		public String emailComment() {

			return "";

		}

		public String emailPattern() {

			return "";

		}

		public String emailOriginalDbColumnName() {

			return "email";

		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public Boolean telephoneIsNullable() {
			return true;
		}

		public Boolean telephoneIsKey() {
			return false;
		}

		public Integer telephoneLength() {
			return null;
		}

		public Integer telephonePrecision() {
			return 0;
		}

		public String telephoneDefault() {

			return null;

		}

		public String telephoneComment() {

			return "";

		}

		public String telephonePattern() {

			return "";

		}

		public String telephoneOriginalDbColumnName() {

			return "telephone";

		}

		public String actif;

		public String getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		public String sexe;

		public String getSexe() {
			return this.sexe;
		}

		public Boolean sexeIsNullable() {
			return true;
		}

		public Boolean sexeIsKey() {
			return false;
		}

		public Integer sexeLength() {
			return null;
		}

		public Integer sexePrecision() {
			return 0;
		}

		public String sexeDefault() {

			return null;

		}

		public String sexeComment() {

			return "";

		}

		public String sexePattern() {

			return "";

		}

		public String sexeOriginalDbColumnName() {

			return "sexe";

		}

		public String salaire;

		public String getSalaire() {
			return this.salaire;
		}

		public Boolean salaireIsNullable() {
			return true;
		}

		public Boolean salaireIsKey() {
			return false;
		}

		public Integer salaireLength() {
			return null;
		}

		public Integer salairePrecision() {
			return 0;
		}

		public String salaireDefault() {

			return null;

		}

		public String salaireComment() {

			return "";

		}

		public String salairePattern() {

			return "";

		}

		public String salaireOriginalDbColumnName() {

			return "salaire";

		}

		public String nb_enfants;

		public String getNb_enfants() {
			return this.nb_enfants;
		}

		public Boolean nb_enfantsIsNullable() {
			return true;
		}

		public Boolean nb_enfantsIsKey() {
			return false;
		}

		public Integer nb_enfantsLength() {
			return null;
		}

		public Integer nb_enfantsPrecision() {
			return 0;
		}

		public String nb_enfantsDefault() {

			return null;

		}

		public String nb_enfantsComment() {

			return "";

		}

		public String nb_enfantsPattern() {

			return "";

		}

		public String nb_enfantsOriginalDbColumnName() {

			return "nb_enfants";

		}

		public String date_inscription;

		public String getDate_inscription() {
			return this.date_inscription;
		}

		public Boolean date_inscriptionIsNullable() {
			return true;
		}

		public Boolean date_inscriptionIsKey() {
			return false;
		}

		public Integer date_inscriptionLength() {
			return null;
		}

		public Integer date_inscriptionPrecision() {
			return 0;
		}

		public String date_inscriptionDefault() {

			return null;

		}

		public String date_inscriptionComment() {

			return "";

		}

		public String date_inscriptionPattern() {

			return "dd/MM/yyyy";

		}

		public String date_inscriptionOriginalDbColumnName() {

			return "date_inscription";

		}

		public String statut_client;

		public String getStatut_client() {
			return this.statut_client;
		}

		public Boolean statut_clientIsNullable() {
			return true;
		}

		public Boolean statut_clientIsKey() {
			return false;
		}

		public Integer statut_clientLength() {
			return null;
		}

		public Integer statut_clientPrecision() {
			return 0;
		}

		public String statut_clientDefault() {

			return null;

		}

		public String statut_clientComment() {

			return "";

		}

		public String statut_clientPattern() {

			return "";

		}

		public String statut_clientOriginalDbColumnName() {

			return "statut_client";

		}

		public String newsletter;

		public String getNewsletter() {
			return this.newsletter;
		}

		public Boolean newsletterIsNullable() {
			return true;
		}

		public Boolean newsletterIsKey() {
			return false;
		}

		public Integer newsletterLength() {
			return null;
		}

		public Integer newsletterPrecision() {
			return 0;
		}

		public String newsletterDefault() {

			return null;

		}

		public String newsletterComment() {

			return "";

		}

		public String newsletterPattern() {

			return "";

		}

		public String newsletterOriginalDbColumnName() {

			return "newsletter";

		}

		public String score_risque;

		public String getScore_risque() {
			return this.score_risque;
		}

		public Boolean score_risqueIsNullable() {
			return true;
		}

		public Boolean score_risqueIsKey() {
			return false;
		}

		public Integer score_risqueLength() {
			return null;
		}

		public Integer score_risquePrecision() {
			return 0;
		}

		public String score_risqueDefault() {

			return null;

		}

		public String score_risqueComment() {

			return "";

		}

		public String score_risquePattern() {

			return "";

		}

		public String score_risqueOriginalDbColumnName() {

			return "score_risque";

		}

		public String id_national;

		public String getId_national() {
			return this.id_national;
		}

		public Boolean id_nationalIsNullable() {
			return true;
		}

		public Boolean id_nationalIsKey() {
			return false;
		}

		public Integer id_nationalLength() {
			return null;
		}

		public Integer id_nationalPrecision() {
			return 0;
		}

		public String id_nationalDefault() {

			return null;

		}

		public String id_nationalComment() {

			return "";

		}

		public String id_nationalPattern() {

			return "";

		}

		public String id_nationalOriginalDbColumnName() {

			return "id_national";

		}

		public String source;

		public String getSource() {
			return this.source;
		}

		public Boolean sourceIsNullable() {
			return true;
		}

		public Boolean sourceIsKey() {
			return false;
		}

		public Integer sourceLength() {
			return null;
		}

		public Integer sourcePrecision() {
			return 0;
		}

		public String sourceDefault() {

			return null;

		}

		public String sourceComment() {

			return "";

		}

		public String sourcePattern() {

			return "";

		}

		public String sourceOriginalDbColumnName() {

			return "source";

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readString(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					this.actif = readString(dis);

					this.sexe = readString(dis);

					this.salaire = readString(dis);

					this.nb_enfants = readString(dis);

					this.date_inscription = readString(dis);

					this.statut_client = readString(dis);

					this.newsletter = readString(dis);

					this.score_risque = readString(dis);

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.date_de_naissance = readString(dis);

					this.email = readString(dis);

					this.telephone = readString(dis);

					this.actif = readString(dis);

					this.sexe = readString(dis);

					this.salaire = readString(dis);

					this.nb_enfants = readString(dis);

					this.date_inscription = readString(dis);

					this.statut_client = readString(dis);

					this.newsletter = readString(dis);

					this.score_risque = readString(dis);

					this.id_national = readString(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.actif, dos);

				// String

				writeString(this.sexe, dos);

				// String

				writeString(this.salaire, dos);

				// String

				writeString(this.nb_enfants, dos);

				// String

				writeString(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// String

				writeString(this.newsletter, dos);

				// String

				writeString(this.score_risque, dos);

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.date_de_naissance, dos);

				// String

				writeString(this.email, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.actif, dos);

				// String

				writeString(this.sexe, dos);

				// String

				writeString(this.salaire, dos);

				// String

				writeString(this.nb_enfants, dos);

				// String

				writeString(this.date_inscription, dos);

				// String

				writeString(this.statut_client, dos);

				// String

				writeString(this.newsletter, dos);

				// String

				writeString(this.score_risque, dos);

				// String

				writeString(this.id_national, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + id);
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",date_de_naissance=" + date_de_naissance);
			sb.append(",email=" + email);
			sb.append(",telephone=" + telephone);
			sb.append(",actif=" + actif);
			sb.append(",sexe=" + sexe);
			sb.append(",salaire=" + salaire);
			sb.append(",nb_enfants=" + nb_enfants);
			sb.append(",date_inscription=" + date_inscription);
			sb.append(",statut_client=" + statut_client);
			sb.append(",newsletter=" + newsletter);
			sb.append(",score_risque=" + score_risque);
			sb.append(",id_national=" + id_national);
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(after_tFileInputDelimited_1Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tFileInputDelimited_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputDelimited_1_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		String cLabel = null;
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				tFileInputDelimited_2Process(globalMap);

				row1Struct row1 = new row1Struct();
				row1Struct row3 = row1;
				row5Struct row5 = new row5Struct();
				row6Struct row6 = new row6Struct();
				row6Struct Personnes = row6;
				OUTStruct OUT = new OUTStruct();

				/**
				 * [tLogRow_7 begin ] start
				 */

				ok_Hash.put("tLogRow_7", false);
				start_Hash.put("tLogRow_7", System.currentTimeMillis());

				currentComponent = "tLogRow_7";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "OUT");
				}

				int tos_count_tLogRow_7 = 0;

				///////////////////////

				class Util_tLogRow_7 {

					String[] des_top = { ".", ".", "-", "+" };

					String[] des_head = { "|=", "=|", "-", "+" };

					String[] des_bottom = { "'", "'", "-", "+" };

					String name = "";

					java.util.List<String[]> list = new java.util.ArrayList<String[]>();

					int[] colLengths = new int[23];

					public void addRow(String[] row) {

						for (int i = 0; i < 23; i++) {
							if (row[i] != null) {
								colLengths[i] = Math.max(colLengths[i], row[i].length());
							}
						}
						list.add(row);
					}

					public void setTableName(String name) {

						this.name = name;
					}

					public StringBuilder format() {

						StringBuilder sb = new StringBuilder();

						sb.append(print(des_top));

						int totals = 0;
						for (int i = 0; i < colLengths.length; i++) {
							totals = totals + colLengths[i];
						}

						// name
						sb.append("|");
						int k = 0;
						for (k = 0; k < (totals + 22 - name.length()) / 2; k++) {
							sb.append(' ');
						}
						sb.append(name);
						for (int i = 0; i < totals + 22 - name.length() - k; i++) {
							sb.append(' ');
						}
						sb.append("|\n");

						// head and rows
						sb.append(print(des_head));
						for (int i = 0; i < list.size(); i++) {

							String[] row = list.get(i);

							java.util.Formatter formatter = new java.util.Formatter(new StringBuilder());

							StringBuilder sbformat = new StringBuilder();
							sbformat.append("|%1$-");
							sbformat.append(colLengths[0]);
							sbformat.append("s");

							sbformat.append("|%2$-");
							sbformat.append(colLengths[1]);
							sbformat.append("s");

							sbformat.append("|%3$-");
							sbformat.append(colLengths[2]);
							sbformat.append("s");

							sbformat.append("|%4$-");
							sbformat.append(colLengths[3]);
							sbformat.append("s");

							sbformat.append("|%5$-");
							sbformat.append(colLengths[4]);
							sbformat.append("s");

							sbformat.append("|%6$-");
							sbformat.append(colLengths[5]);
							sbformat.append("s");

							sbformat.append("|%7$-");
							sbformat.append(colLengths[6]);
							sbformat.append("s");

							sbformat.append("|%8$-");
							sbformat.append(colLengths[7]);
							sbformat.append("s");

							sbformat.append("|%9$-");
							sbformat.append(colLengths[8]);
							sbformat.append("s");

							sbformat.append("|%10$-");
							sbformat.append(colLengths[9]);
							sbformat.append("s");

							sbformat.append("|%11$-");
							sbformat.append(colLengths[10]);
							sbformat.append("s");

							sbformat.append("|%12$-");
							sbformat.append(colLengths[11]);
							sbformat.append("s");

							sbformat.append("|%13$-");
							sbformat.append(colLengths[12]);
							sbformat.append("s");

							sbformat.append("|%14$-");
							sbformat.append(colLengths[13]);
							sbformat.append("s");

							sbformat.append("|%15$-");
							sbformat.append(colLengths[14]);
							sbformat.append("s");

							sbformat.append("|%16$-");
							sbformat.append(colLengths[15]);
							sbformat.append("s");

							sbformat.append("|%17$-");
							sbformat.append(colLengths[16]);
							sbformat.append("s");

							sbformat.append("|%18$-");
							sbformat.append(colLengths[17]);
							sbformat.append("s");

							sbformat.append("|%19$-");
							sbformat.append(colLengths[18]);
							sbformat.append("s");

							sbformat.append("|%20$-");
							sbformat.append(colLengths[19]);
							sbformat.append("s");

							sbformat.append("|%21$-");
							sbformat.append(colLengths[20]);
							sbformat.append("s");

							sbformat.append("|%22$-");
							sbformat.append(colLengths[21]);
							sbformat.append("s");

							sbformat.append("|%23$-");
							sbformat.append(colLengths[22]);
							sbformat.append("s");

							sbformat.append("|\n");

							formatter.format(sbformat.toString(), (Object[]) row);

							sb.append(formatter.toString());
							if (i == 0)
								sb.append(print(des_head)); // print the head
						}

						// end
						sb.append(print(des_bottom));
						return sb;
					}

					private StringBuilder print(String[] fillChars) {
						StringBuilder sb = new StringBuilder();
						// first column
						sb.append(fillChars[0]);
						for (int i = 0; i < colLengths[0] - fillChars[0].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);

						for (int i = 0; i < colLengths[1] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[2] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[3] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[4] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[5] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[6] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[7] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[8] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[9] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[10] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[11] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[12] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[13] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[14] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[15] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[16] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[17] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[18] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[19] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[20] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[21] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);

						// last column
						for (int i = 0; i < colLengths[22] - fillChars[1].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[1]);
						sb.append("\n");
						return sb;
					}

					public boolean isTableEmpty() {
						if (list.size() > 1)
							return false;
						return true;
					}
				}
				Util_tLogRow_7 util_tLogRow_7 = new Util_tLogRow_7();
				util_tLogRow_7.setTableName("JOINTURE");
				util_tLogRow_7.addRow(new String[] { "nom", "prenom", "date_de_naissance", "email", "telephone",
						"actif", "sexe", "salaire", "nb_enfants", "date_inscription", "statut_client", "newsletter",
						"score_risque", "id_national", "source", "numero", "rue", "ville", "code_postal", "pays",
						"latitude", "longitude", "actif_1", });
				StringBuilder strBuffer_tLogRow_7 = null;
				int nb_line_tLogRow_7 = 0;
///////////////////////    			

				/**
				 * [tLogRow_7 begin ] stop
				 */

				/**
				 * [tMap_1 begin ] start
				 */

				ok_Hash.put("tMap_1", false);
				start_Hash.put("tMap_1", System.currentTimeMillis());

				currentComponent = "tMap_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "Personnes");
				}

				int tos_count_tMap_1 = 0;

// ###############################
// # Lookup's keys initialization

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<AdressesStruct> tHash_Lookup_Adresses = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<AdressesStruct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<AdressesStruct>) globalMap
						.get("tHash_Lookup_Adresses"));

				AdressesStruct AdressesHashKey = new AdressesStruct();
				AdressesStruct AdressesDefault = new AdressesStruct();
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_1__Struct {
				}
				Var__tMap_1__Struct Var__tMap_1 = new Var__tMap_1__Struct();
// ###############################

// ###############################
// # Outputs initialization
				OUTStruct OUT_tmp = new OUTStruct();
// ###############################

				/**
				 * [tMap_1 begin ] stop
				 */

				/**
				 * [tLogRow_3 begin ] start
				 */

				ok_Hash.put("tLogRow_3", false);
				start_Hash.put("tLogRow_3", System.currentTimeMillis());

				currentComponent = "tLogRow_3";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row6");
				}

				int tos_count_tLogRow_3 = 0;

				/**
				 * [tLogRow_3 begin ] stop
				 */

				/**
				 * [tConvertType_1 begin ] start
				 */

				ok_Hash.put("tConvertType_1", false);
				start_Hash.put("tConvertType_1", System.currentTimeMillis());

				currentComponent = "tConvertType_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row5");
				}

				int tos_count_tConvertType_1 = 0;

				int nb_line_tConvertType_1 = 0;

				/**
				 * [tConvertType_1 begin ] stop
				 */

				/**
				 * [tSchemaComplianceCheck_1 begin ] start
				 */

				ok_Hash.put("tSchemaComplianceCheck_1", false);
				start_Hash.put("tSchemaComplianceCheck_1", System.currentTimeMillis());

				currentComponent = "tSchemaComplianceCheck_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row3");
				}

				int tos_count_tSchemaComplianceCheck_1 = 0;

				class RowSetValueUtil_tSchemaComplianceCheck_1 {

					boolean ifPassedThrough = true;
					int errorCodeThrough = 0;
					String errorMessageThrough = "";
					int resultErrorCodeThrough = 0;
					String resultErrorMessageThrough = "";
					String tmpContentThrough = null;

					boolean ifPassed = true;
					int errorCode = 0;
					String errorMessage = "";

					void handleBigdecimalPrecision(String data, int iPrecision, int maxLength) {
						// number of digits before the decimal point(ignoring frontend zeroes)
						int len1 = 0;
						int len2 = 0;
						ifPassed = true;
						errorCode = 0;
						errorMessage = "";
						if (data.startsWith("-")) {
							data = data.substring(1);
						}
						data = org.apache.commons.lang.StringUtils.stripStart(data, "0");

						if (data.indexOf(".") >= 0) {
							len1 = data.indexOf(".");
							data = org.apache.commons.lang.StringUtils.stripEnd(data, "0");
							len2 = data.length() - (len1 + 1);
						} else {
							len1 = data.length();
						}

						if (iPrecision < len2) {
							ifPassed = false;
							errorCode += 8;
							errorMessage += "|precision Non-matches";
						} else if (maxLength < len1 + iPrecision) {
							ifPassed = false;
							errorCode += 8;
							errorMessage += "|invalid Length setting is unsuitable for Precision";
						}
					}

					int handleErrorCode(int errorCode, int resultErrorCode) {
						if (errorCode > 0) {
							if (resultErrorCode > 0) {
								resultErrorCode = 16;
							} else {
								resultErrorCode = errorCode;
							}
						}
						return resultErrorCode;
					}

					String handleErrorMessage(String errorMessage, String resultErrorMessage, String columnLabel) {
						if (errorMessage.length() > 0) {
							if (resultErrorMessage.length() > 0) {
								resultErrorMessage += ";" + errorMessage.replaceFirst("\\|", columnLabel);
							} else {
								resultErrorMessage = errorMessage.replaceFirst("\\|", columnLabel);
							}
						}
						return resultErrorMessage;
					}

					void reset() {
						ifPassedThrough = true;
						errorCodeThrough = 0;
						errorMessageThrough = "";
						resultErrorCodeThrough = 0;
						resultErrorMessageThrough = "";
						tmpContentThrough = null;

						ifPassed = true;
						errorCode = 0;
						errorMessage = "";
					}

					void setRowValue_0(row1Struct row3) {
						try {
							if (row3.id != null && (!"".equals(row3.id))) {
								Integer tester_tSchemaComplianceCheck_1 = Integer.valueOf(row3.id);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.id != null && (!"".equals(row3.id))) {
							tmpContentThrough = row3.id.toString();
							if (tmpContentThrough.length() > 11) {

								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"id:");
						errorMessageThrough = "";
						try {
							if (row3.nom != null && (!"".equals(row3.nom))) {
								String tester_tSchemaComplianceCheck_1 = String.valueOf(row3.nom);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.nom != null && (!"".equals(row3.nom))) {
							if (row3.nom.length() > 30) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"nom:");
						errorMessageThrough = "";
						try {
							if (row3.prenom != null && (!"".equals(row3.prenom))) {
								String tester_tSchemaComplianceCheck_1 = String.valueOf(row3.prenom);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.prenom != null && (!"".equals(row3.prenom))) {
							if (row3.prenom.length() > 30) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"prenom:");
						errorMessageThrough = "";
						try {
							if (row3.date_de_naissance != null && (!"".equals(row3.date_de_naissance))) {
								if (!TalendDate.isDate((row3.date_de_naissance).toString(), "dd/MM/yyyy", false))
									throw new IllegalArgumentException("Data format not matches");
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong DATE pattern or wrong DATE data";
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"date_de_naissance:");
						errorMessageThrough = "";
						try {
							if (row3.email != null && (!"".equals(row3.email))) {
								String tester_tSchemaComplianceCheck_1 = String.valueOf(row3.email);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.email != null && (!"".equals(row3.email))) {
							if (row3.email.length() > 30) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"email:");
						errorMessageThrough = "";
						try {
							if (row3.telephone != null && (!"".equals(row3.telephone))) {
								String tester_tSchemaComplianceCheck_1 = String.valueOf(row3.telephone);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.telephone != null && (!"".equals(row3.telephone))) {
							if (row3.telephone.length() > 10) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"telephone:");
						errorMessageThrough = "";
						try {
							if (row3.actif != null && (!"".equals(row3.actif))) {
								if (!("true".equals(row3.actif) || "false".equals(row3.actif))) {
									throw new java.lang.Exception("Wrong Boolean type!");
								}
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"actif:");
						errorMessageThrough = "";
						try {
							if (row3.sexe != null && (!"".equals(row3.sexe))) {
								String tester_tSchemaComplianceCheck_1 = String.valueOf(row3.sexe);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.sexe != null && (!"".equals(row3.sexe))) {
							if (row3.sexe.length() > 1) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"sexe:");
						errorMessageThrough = "";
						try {
							if (row3.salaire != null && (!"".equals(row3.salaire))) {
								Double tester_tSchemaComplianceCheck_1 = Double.valueOf(row3.salaire);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"salaire:");
						errorMessageThrough = "";
						try {
							if (row3.nb_enfants != null && (!"".equals(row3.nb_enfants))) {
								Integer tester_tSchemaComplianceCheck_1 = Integer.valueOf(row3.nb_enfants);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.nb_enfants != null && (!"".equals(row3.nb_enfants))) {
							tmpContentThrough = row3.nb_enfants.toString();
							if (tmpContentThrough.length() > 1) {

								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"nb_enfants:");
						errorMessageThrough = "";
						try {
							if (row3.date_inscription != null && (!"".equals(row3.date_inscription))) {
								if (!TalendDate.isDate((row3.date_inscription).toString(), "dd/MM/yyyy", false))
									throw new IllegalArgumentException("Data format not matches");
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong DATE pattern or wrong DATE data";
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"date_inscription:");
						errorMessageThrough = "";
						try {
							if (row3.statut_client != null && (!"".equals(row3.statut_client))) {
								String tester_tSchemaComplianceCheck_1 = String.valueOf(row3.statut_client);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.statut_client != null && (!"".equals(row3.statut_client))) {
							if (row3.statut_client.length() > 10) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"statut_client:");
						errorMessageThrough = "";
						try {
							if (row3.newsletter != null && (!"".equals(row3.newsletter))) {
								if (!("true".equals(row3.newsletter) || "false".equals(row3.newsletter))) {
									throw new java.lang.Exception("Wrong Boolean type!");
								}
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"newsletter:");
						errorMessageThrough = "";
						try {
							if (row3.score_risque != null && (!"".equals(row3.score_risque))) {
								Double tester_tSchemaComplianceCheck_1 = Double.valueOf(row3.score_risque);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"score_risque:");
						errorMessageThrough = "";
						try {
							if (row3.id_national != null && (!"".equals(row3.id_national))) {
								String tester_tSchemaComplianceCheck_1 = String.valueOf(row3.id_national);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.id_national != null && (!"".equals(row3.id_national))) {
							if (row3.id_national.length() > 20) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"id_national:");
						errorMessageThrough = "";
						try {
							if (row3.source != null && (!"".equals(row3.source))) {
								String tester_tSchemaComplianceCheck_1 = String.valueOf(row3.source);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_1_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row3.source != null && (!"".equals(row3.source))) {
							if (row3.source.length() > 3) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"source:");
						errorMessageThrough = "";
					}
				}
				RowSetValueUtil_tSchemaComplianceCheck_1 rsvUtil_tSchemaComplianceCheck_1 = new RowSetValueUtil_tSchemaComplianceCheck_1();

				/**
				 * [tSchemaComplianceCheck_1 begin ] stop
				 */

				/**
				 * [tLogRow_1 begin ] start
				 */

				ok_Hash.put("tLogRow_1", false);
				start_Hash.put("tLogRow_1", System.currentTimeMillis());

				currentComponent = "tLogRow_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row1");
				}

				int tos_count_tLogRow_1 = 0;

				/**
				 * [tLogRow_1 begin ] stop
				 */

				/**
				 * [tFileInputDelimited_1 begin ] start
				 */

				ok_Hash.put("tFileInputDelimited_1", false);
				start_Hash.put("tFileInputDelimited_1", System.currentTimeMillis());

				currentComponent = "tFileInputDelimited_1";

				int tos_count_tFileInputDelimited_1 = 0;

				final routines.system.RowState rowstate_tFileInputDelimited_1 = new routines.system.RowState();

				int nb_line_tFileInputDelimited_1 = 0;
				org.talend.fileprocess.FileInputDelimited fid_tFileInputDelimited_1 = null;
				int limit_tFileInputDelimited_1 = -1;
				try {

					Object filename_tFileInputDelimited_1 = context.sCheminFichierPersonnesIN;
					if (filename_tFileInputDelimited_1 instanceof java.io.InputStream) {

						int footer_value_tFileInputDelimited_1 = 0, random_value_tFileInputDelimited_1 = -1;
						if (footer_value_tFileInputDelimited_1 > 0 || random_value_tFileInputDelimited_1 > 0) {
							throw new java.lang.Exception(
									"When the input source is a stream,footer and random shouldn't be bigger than 0.");
						}

					}
					try {
						fid_tFileInputDelimited_1 = new org.talend.fileprocess.FileInputDelimited(
								context.sCheminFichierPersonnesIN, "UTF-8", ";", "\n", true, 1, 0,
								limit_tFileInputDelimited_1, -1, false);
					} catch (java.lang.Exception e) {
						globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE", e.getMessage());

						System.err.println(e.getMessage());

					}

					while (fid_tFileInputDelimited_1 != null && fid_tFileInputDelimited_1.nextRecord()) {
						rowstate_tFileInputDelimited_1.reset();

						row1 = null;

						boolean whetherReject_tFileInputDelimited_1 = false;
						row1 = new row1Struct();
						try {

							int columnIndexWithD_tFileInputDelimited_1 = 0;

							columnIndexWithD_tFileInputDelimited_1 = 0;

							row1.id = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 1;

							row1.nom = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 2;

							row1.prenom = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 3;

							row1.date_de_naissance = fid_tFileInputDelimited_1
									.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 4;

							row1.email = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 5;

							row1.telephone = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 6;

							row1.actif = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 7;

							row1.sexe = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 8;

							row1.salaire = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 9;

							row1.nb_enfants = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 10;

							row1.date_inscription = fid_tFileInputDelimited_1
									.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 11;

							row1.statut_client = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 12;

							row1.newsletter = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 13;

							row1.score_risque = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 14;

							row1.id_national = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							columnIndexWithD_tFileInputDelimited_1 = 15;

							row1.source = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							if (rowstate_tFileInputDelimited_1.getException() != null) {
								throw rowstate_tFileInputDelimited_1.getException();
							}

						} catch (java.lang.Exception e) {
							globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE", e.getMessage());
							whetherReject_tFileInputDelimited_1 = true;

							System.err.println(e.getMessage());
							row1 = null;

						}

						/**
						 * [tFileInputDelimited_1 begin ] stop
						 */

						/**
						 * [tFileInputDelimited_1 main ] start
						 */

						currentComponent = "tFileInputDelimited_1";

						tos_count_tFileInputDelimited_1++;

						/**
						 * [tFileInputDelimited_1 main ] stop
						 */

						/**
						 * [tFileInputDelimited_1 process_data_begin ] start
						 */

						currentComponent = "tFileInputDelimited_1";

						/**
						 * [tFileInputDelimited_1 process_data_begin ] stop
						 */
// Start of branch "row1"
						if (row1 != null) {

							/**
							 * [tLogRow_1 main ] start
							 */

							currentComponent = "tLogRow_1";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row1"

								);
							}

							row3 = row1;

							tos_count_tLogRow_1++;

							/**
							 * [tLogRow_1 main ] stop
							 */

							/**
							 * [tLogRow_1 process_data_begin ] start
							 */

							currentComponent = "tLogRow_1";

							/**
							 * [tLogRow_1 process_data_begin ] stop
							 */

							/**
							 * [tSchemaComplianceCheck_1 main ] start
							 */

							currentComponent = "tSchemaComplianceCheck_1";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row3"

								);
							}

							row5 = null;
							rsvUtil_tSchemaComplianceCheck_1.setRowValue_0(row3);
							if (rsvUtil_tSchemaComplianceCheck_1.ifPassedThrough) {
								row5 = new row5Struct();
								row5.id = row3.id;
								row5.nom = row3.nom;
								row5.prenom = row3.prenom;
								row5.date_de_naissance = row3.date_de_naissance;
								row5.email = row3.email;
								row5.telephone = row3.telephone;
								row5.actif = row3.actif;
								row5.sexe = row3.sexe;
								row5.salaire = row3.salaire;
								row5.nb_enfants = row3.nb_enfants;
								row5.date_inscription = row3.date_inscription;
								row5.statut_client = row3.statut_client;
								row5.newsletter = row3.newsletter;
								row5.score_risque = row3.score_risque;
								row5.id_national = row3.id_national;
								row5.source = row3.source;
							}
							rsvUtil_tSchemaComplianceCheck_1.reset();

							tos_count_tSchemaComplianceCheck_1++;

							/**
							 * [tSchemaComplianceCheck_1 main ] stop
							 */

							/**
							 * [tSchemaComplianceCheck_1 process_data_begin ] start
							 */

							currentComponent = "tSchemaComplianceCheck_1";

							/**
							 * [tSchemaComplianceCheck_1 process_data_begin ] stop
							 */
// Start of branch "row5"
							if (row5 != null) {

								/**
								 * [tConvertType_1 main ] start
								 */

								currentComponent = "tConvertType_1";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "row5"

									);
								}

								row6 = new row6Struct();
								boolean bHasError_tConvertType_1 = false;
								try {
									if ("".equals(row5.id)) {
										row5.id = null;
									}
									row6.id = TypeConvert.String2Integer(row5.id);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.nom)) {
										row5.nom = null;
									}
									row6.nom = TypeConvert.String2String(row5.nom);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.prenom)) {
										row5.prenom = null;
									}
									row6.prenom = TypeConvert.String2String(row5.prenom);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.date_de_naissance)) {
										row5.date_de_naissance = null;
									}
									row6.date_de_naissance = TypeConvert.String2Date(row5.date_de_naissance,
											"dd/MM/yyyy");
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.email)) {
										row5.email = null;
									}
									row6.email = TypeConvert.String2String(row5.email);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.telephone)) {
										row5.telephone = null;
									}
									row6.telephone = TypeConvert.String2String(row5.telephone);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.actif)) {
										row5.actif = null;
									}
									row6.actif = TypeConvert.String2Boolean(row5.actif);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.sexe)) {
										row5.sexe = null;
									}
									row6.sexe = TypeConvert.String2String(row5.sexe);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.salaire)) {
										row5.salaire = null;
									}
									row6.salaire = TypeConvert.String2Double(row5.salaire);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.nb_enfants)) {
										row5.nb_enfants = null;
									}
									row6.nb_enfants = TypeConvert.String2Integer(row5.nb_enfants);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.date_inscription)) {
										row5.date_inscription = null;
									}
									row6.date_inscription = TypeConvert.String2Date(row5.date_inscription,
											"dd/MM/yyyy");
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.statut_client)) {
										row5.statut_client = null;
									}
									row6.statut_client = TypeConvert.String2String(row5.statut_client);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.newsletter)) {
										row5.newsletter = null;
									}
									row6.newsletter = TypeConvert.String2Boolean(row5.newsletter);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.score_risque)) {
										row5.score_risque = null;
									}
									row6.score_risque = TypeConvert.String2Double(row5.score_risque);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.id_national)) {
										row5.id_national = null;
									}
									row6.id_national = TypeConvert.String2String(row5.id_national);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row5.source)) {
										row5.source = null;
									}
									row6.source = TypeConvert.String2String(row5.source);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_1_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_1 = true;
									System.err.println(e.getMessage());
								}
								if (bHasError_tConvertType_1) {
									row6 = null;
								}

								nb_line_tConvertType_1++;

								tos_count_tConvertType_1++;

								/**
								 * [tConvertType_1 main ] stop
								 */

								/**
								 * [tConvertType_1 process_data_begin ] start
								 */

								currentComponent = "tConvertType_1";

								/**
								 * [tConvertType_1 process_data_begin ] stop
								 */
// Start of branch "row6"
								if (row6 != null) {

									/**
									 * [tLogRow_3 main ] start
									 */

									currentComponent = "tLogRow_3";

									if (execStat) {
										runStat.updateStatOnConnection(iterateId, 1, 1

												, "row6"

										);
									}

									Personnes = row6;

									tos_count_tLogRow_3++;

									/**
									 * [tLogRow_3 main ] stop
									 */

									/**
									 * [tLogRow_3 process_data_begin ] start
									 */

									currentComponent = "tLogRow_3";

									/**
									 * [tLogRow_3 process_data_begin ] stop
									 */

									/**
									 * [tMap_1 main ] start
									 */

									currentComponent = "tMap_1";

									if (execStat) {
										runStat.updateStatOnConnection(iterateId, 1, 1

												, "Personnes"

										);
									}

									boolean hasCasePrimitiveKeyWithNull_tMap_1 = false;

									AdressesStruct Adresses = null;

									// ###############################
									// # Input tables (lookups)

									boolean rejectedInnerJoin_tMap_1 = false;
									boolean mainRowRejected_tMap_1 = false;

									///////////////////////////////////////////////
									// Starting Lookup Table "Adresses"
									///////////////////////////////////////////////

									boolean forceLoopAdresses = false;

									AdressesStruct AdressesObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_1) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_1 = false;

										AdressesHashKey.personne_id = Personnes.id;

										AdressesHashKey.hashCodeDirty = true;

										tHash_Lookup_Adresses.lookup(AdressesHashKey);

										if (!tHash_Lookup_Adresses.hasNext()) { // G_TM_M_090

											forceLoopAdresses = true;

										} // G_TM_M_090

									} // G_TM_M_020

									else { // G 20 - G 21
										forceLoopAdresses = true;
									} // G 21

									while ((tHash_Lookup_Adresses != null && tHash_Lookup_Adresses.hasNext())
											|| forceLoopAdresses) { // G_TM_M_043

										// CALL close loop of lookup 'Adresses'

										AdressesStruct fromLookup_Adresses = null;
										Adresses = AdressesDefault;

										if (!forceLoopAdresses) { // G 46

											fromLookup_Adresses = tHash_Lookup_Adresses.next();

											if (fromLookup_Adresses != null) {
												Adresses = fromLookup_Adresses;
											}

										} // G 46

										forceLoopAdresses = false;

										// ###############################
										{ // start of Var scope

											// ###############################
											// # Vars tables

											Var__tMap_1__Struct Var = Var__tMap_1;// ###############################
											// ###############################
											// # Output tables

											OUT = null;

// # Output table : 'OUT'
											OUT_tmp.nom = Personnes.nom;
											OUT_tmp.prenom = Personnes.prenom;
											OUT_tmp.date_de_naissance = Personnes.date_de_naissance;
											OUT_tmp.email = Personnes.email;
											OUT_tmp.telephone = Personnes.telephone;
											OUT_tmp.actif = Personnes.actif;
											OUT_tmp.sexe = Personnes.sexe;
											OUT_tmp.salaire = Personnes.salaire;
											OUT_tmp.nb_enfants = Personnes.nb_enfants;
											OUT_tmp.date_inscription = Personnes.date_inscription;
											OUT_tmp.statut_client = Personnes.statut_client;
											OUT_tmp.newsletter = Personnes.newsletter;
											OUT_tmp.score_risque = Personnes.score_risque;
											OUT_tmp.id_national = Personnes.id_national;
											OUT_tmp.source = Personnes.source;
											OUT_tmp.numero = Adresses.numero;
											OUT_tmp.rue = Adresses.rue;
											OUT_tmp.ville = Adresses.ville;
											OUT_tmp.code_postal = Adresses.code_postal;
											OUT_tmp.pays = Adresses.pays;
											OUT_tmp.latitude = Adresses.latitude;
											OUT_tmp.longitude = Adresses.longitude;
											OUT_tmp.actif_1 = Adresses.actif;
											OUT = OUT_tmp;
// ###############################

										} // end of Var scope

										rejectedInnerJoin_tMap_1 = false;

										tos_count_tMap_1++;

										/**
										 * [tMap_1 main ] stop
										 */

										/**
										 * [tMap_1 process_data_begin ] start
										 */

										currentComponent = "tMap_1";

										/**
										 * [tMap_1 process_data_begin ] stop
										 */
// Start of branch "OUT"
										if (OUT != null) {

											/**
											 * [tLogRow_7 main ] start
											 */

											currentComponent = "tLogRow_7";

											if (execStat) {
												runStat.updateStatOnConnection(iterateId, 1, 1

														, "OUT"

												);
											}

///////////////////////		

											String[] row_tLogRow_7 = new String[23];

											if (OUT.nom != null) { //
												row_tLogRow_7[0] = String.valueOf(OUT.nom);

											} //

											if (OUT.prenom != null) { //
												row_tLogRow_7[1] = String.valueOf(OUT.prenom);

											} //

											if (OUT.date_de_naissance != null) { //
												row_tLogRow_7[2] = FormatterUtils.format_Date(OUT.date_de_naissance,
														"dd/MM/yyyy");

											} //

											if (OUT.email != null) { //
												row_tLogRow_7[3] = String.valueOf(OUT.email);

											} //

											if (OUT.telephone != null) { //
												row_tLogRow_7[4] = String.valueOf(OUT.telephone);

											} //

											if (OUT.actif != null) { //
												row_tLogRow_7[5] = String.valueOf(OUT.actif);

											} //

											if (OUT.sexe != null) { //
												row_tLogRow_7[6] = String.valueOf(OUT.sexe);

											} //

											if (OUT.salaire != null) { //
												row_tLogRow_7[7] = FormatterUtils.formatUnwithE(OUT.salaire);

											} //

											if (OUT.nb_enfants != null) { //
												row_tLogRow_7[8] = String.valueOf(OUT.nb_enfants);

											} //

											if (OUT.date_inscription != null) { //
												row_tLogRow_7[9] = FormatterUtils.format_Date(OUT.date_inscription,
														"dd/MM/yyyy");

											} //

											if (OUT.statut_client != null) { //
												row_tLogRow_7[10] = String.valueOf(OUT.statut_client);

											} //

											if (OUT.newsletter != null) { //
												row_tLogRow_7[11] = String.valueOf(OUT.newsletter);

											} //

											if (OUT.score_risque != null) { //
												row_tLogRow_7[12] = FormatterUtils.formatUnwithE(OUT.score_risque);

											} //

											if (OUT.id_national != null) { //
												row_tLogRow_7[13] = String.valueOf(OUT.id_national);

											} //

											if (OUT.source != null) { //
												row_tLogRow_7[14] = String.valueOf(OUT.source);

											} //

											if (OUT.numero != null) { //
												row_tLogRow_7[15] = String.valueOf(OUT.numero);

											} //

											if (OUT.rue != null) { //
												row_tLogRow_7[16] = String.valueOf(OUT.rue);

											} //

											if (OUT.ville != null) { //
												row_tLogRow_7[17] = String.valueOf(OUT.ville);

											} //

											if (OUT.code_postal != null) { //
												row_tLogRow_7[18] = String.valueOf(OUT.code_postal);

											} //

											if (OUT.pays != null) { //
												row_tLogRow_7[19] = String.valueOf(OUT.pays);

											} //

											if (OUT.latitude != null) { //
												row_tLogRow_7[20] = FormatterUtils.formatUnwithE(OUT.latitude);

											} //

											if (OUT.longitude != null) { //
												row_tLogRow_7[21] = FormatterUtils.formatUnwithE(OUT.longitude);

											} //

											if (OUT.actif_1 != null) { //
												row_tLogRow_7[22] = String.valueOf(OUT.actif_1);

											} //

											util_tLogRow_7.addRow(row_tLogRow_7);
											nb_line_tLogRow_7++;
//////

//////                    

///////////////////////    			

											tos_count_tLogRow_7++;

											/**
											 * [tLogRow_7 main ] stop
											 */

											/**
											 * [tLogRow_7 process_data_begin ] start
											 */

											currentComponent = "tLogRow_7";

											/**
											 * [tLogRow_7 process_data_begin ] stop
											 */

											/**
											 * [tLogRow_7 process_data_end ] start
											 */

											currentComponent = "tLogRow_7";

											/**
											 * [tLogRow_7 process_data_end ] stop
											 */

										} // End of branch "OUT"

									} // close loop of lookup 'Adresses' // G_TM_M_043

									/**
									 * [tMap_1 process_data_end ] start
									 */

									currentComponent = "tMap_1";

									/**
									 * [tMap_1 process_data_end ] stop
									 */

									/**
									 * [tLogRow_3 process_data_end ] start
									 */

									currentComponent = "tLogRow_3";

									/**
									 * [tLogRow_3 process_data_end ] stop
									 */

								} // End of branch "row6"

								/**
								 * [tConvertType_1 process_data_end ] start
								 */

								currentComponent = "tConvertType_1";

								/**
								 * [tConvertType_1 process_data_end ] stop
								 */

							} // End of branch "row5"

							/**
							 * [tSchemaComplianceCheck_1 process_data_end ] start
							 */

							currentComponent = "tSchemaComplianceCheck_1";

							/**
							 * [tSchemaComplianceCheck_1 process_data_end ] stop
							 */

							/**
							 * [tLogRow_1 process_data_end ] start
							 */

							currentComponent = "tLogRow_1";

							/**
							 * [tLogRow_1 process_data_end ] stop
							 */

						} // End of branch "row1"

						/**
						 * [tFileInputDelimited_1 process_data_end ] start
						 */

						currentComponent = "tFileInputDelimited_1";

						/**
						 * [tFileInputDelimited_1 process_data_end ] stop
						 */

						/**
						 * [tFileInputDelimited_1 end ] start
						 */

						currentComponent = "tFileInputDelimited_1";

					}
				} finally {
					if (!((Object) (context.sCheminFichierPersonnesIN) instanceof java.io.InputStream)) {
						if (fid_tFileInputDelimited_1 != null) {
							fid_tFileInputDelimited_1.close();
						}
					}
					if (fid_tFileInputDelimited_1 != null) {
						globalMap.put("tFileInputDelimited_1_NB_LINE", fid_tFileInputDelimited_1.getRowNumber());

					}
				}

				ok_Hash.put("tFileInputDelimited_1", true);
				end_Hash.put("tFileInputDelimited_1", System.currentTimeMillis());

				/**
				 * [tFileInputDelimited_1 end ] stop
				 */

				/**
				 * [tLogRow_1 end ] start
				 */

				currentComponent = "tLogRow_1";

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row1");
				}

				ok_Hash.put("tLogRow_1", true);
				end_Hash.put("tLogRow_1", System.currentTimeMillis());

				/**
				 * [tLogRow_1 end ] stop
				 */

				/**
				 * [tSchemaComplianceCheck_1 end ] start
				 */

				currentComponent = "tSchemaComplianceCheck_1";

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row3");
				}

				ok_Hash.put("tSchemaComplianceCheck_1", true);
				end_Hash.put("tSchemaComplianceCheck_1", System.currentTimeMillis());

				/**
				 * [tSchemaComplianceCheck_1 end ] stop
				 */

				/**
				 * [tConvertType_1 end ] start
				 */

				currentComponent = "tConvertType_1";

				globalMap.put("tConvertType_1_NB_LINE", nb_line_tConvertType_1);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row5");
				}

				ok_Hash.put("tConvertType_1", true);
				end_Hash.put("tConvertType_1", System.currentTimeMillis());

				/**
				 * [tConvertType_1 end ] stop
				 */

				/**
				 * [tLogRow_3 end ] start
				 */

				currentComponent = "tLogRow_3";

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row6");
				}

				ok_Hash.put("tLogRow_3", true);
				end_Hash.put("tLogRow_3", System.currentTimeMillis());

				/**
				 * [tLogRow_3 end ] stop
				 */

				/**
				 * [tMap_1 end ] start
				 */

				currentComponent = "tMap_1";

// ###############################
// # Lookup hashes releasing
				if (tHash_Lookup_Adresses != null) {
					tHash_Lookup_Adresses.endGet();
				}
				globalMap.remove("tHash_Lookup_Adresses");

// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "Personnes");
				}

				ok_Hash.put("tMap_1", true);
				end_Hash.put("tMap_1", System.currentTimeMillis());

				/**
				 * [tMap_1 end ] stop
				 */

				/**
				 * [tLogRow_7 end ] start
				 */

				currentComponent = "tLogRow_7";

//////

				java.io.PrintStream consoleOut_tLogRow_7 = null;
				if (globalMap.get("tLogRow_CONSOLE") != null) {
					consoleOut_tLogRow_7 = (java.io.PrintStream) globalMap.get("tLogRow_CONSOLE");
				} else {
					consoleOut_tLogRow_7 = new java.io.PrintStream(new java.io.BufferedOutputStream(System.out));
					globalMap.put("tLogRow_CONSOLE", consoleOut_tLogRow_7);
				}

				consoleOut_tLogRow_7.println(util_tLogRow_7.format().toString());
				consoleOut_tLogRow_7.flush();
//////
				globalMap.put("tLogRow_7_NB_LINE", nb_line_tLogRow_7);

///////////////////////    			

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "OUT");
				}

				ok_Hash.put("tLogRow_7", true);
				end_Hash.put("tLogRow_7", System.currentTimeMillis());

				/**
				 * [tLogRow_7 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, cLabel, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			// free memory for "tMap_1"
			globalMap.remove("tHash_Lookup_Adresses");

			try {

				/**
				 * [tFileInputDelimited_1 finally ] start
				 */

				currentComponent = "tFileInputDelimited_1";

				/**
				 * [tFileInputDelimited_1 finally ] stop
				 */

				/**
				 * [tLogRow_1 finally ] start
				 */

				currentComponent = "tLogRow_1";

				/**
				 * [tLogRow_1 finally ] stop
				 */

				/**
				 * [tSchemaComplianceCheck_1 finally ] start
				 */

				currentComponent = "tSchemaComplianceCheck_1";

				/**
				 * [tSchemaComplianceCheck_1 finally ] stop
				 */

				/**
				 * [tConvertType_1 finally ] start
				 */

				currentComponent = "tConvertType_1";

				/**
				 * [tConvertType_1 finally ] stop
				 */

				/**
				 * [tLogRow_3 finally ] start
				 */

				currentComponent = "tLogRow_3";

				/**
				 * [tLogRow_3 finally ] stop
				 */

				/**
				 * [tMap_1 finally ] start
				 */

				currentComponent = "tMap_1";

				/**
				 * [tMap_1 finally ] stop
				 */

				/**
				 * [tLogRow_7 finally ] start
				 */

				currentComponent = "tLogRow_7";

				/**
				 * [tLogRow_7 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputDelimited_1_SUBPROCESS_STATE", 1);
	}

	public static class AdressesStruct implements routines.system.IPersistableComparableLookupRow<AdressesStruct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public Integer id;

		public Integer getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return true;
		}

		public Integer idLength() {
			return 11;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public Integer personne_id;

		public Integer getPersonne_id() {
			return this.personne_id;
		}

		public Boolean personne_idIsNullable() {
			return true;
		}

		public Boolean personne_idIsKey() {
			return false;
		}

		public Integer personne_idLength() {
			return 11;
		}

		public Integer personne_idPrecision() {
			return 0;
		}

		public String personne_idDefault() {

			return null;

		}

		public String personne_idComment() {

			return "";

		}

		public String personne_idPattern() {

			return "";

		}

		public String personne_idOriginalDbColumnName() {

			return "personne_id";

		}

		public Integer numero;

		public Integer getNumero() {
			return this.numero;
		}

		public Boolean numeroIsNullable() {
			return true;
		}

		public Boolean numeroIsKey() {
			return false;
		}

		public Integer numeroLength() {
			return 11;
		}

		public Integer numeroPrecision() {
			return 0;
		}

		public String numeroDefault() {

			return null;

		}

		public String numeroComment() {

			return "";

		}

		public String numeroPattern() {

			return "";

		}

		public String numeroOriginalDbColumnName() {

			return "numero";

		}

		public String rue;

		public String getRue() {
			return this.rue;
		}

		public Boolean rueIsNullable() {
			return true;
		}

		public Boolean rueIsKey() {
			return false;
		}

		public Integer rueLength() {
			return 50;
		}

		public Integer ruePrecision() {
			return 0;
		}

		public String rueDefault() {

			return null;

		}

		public String rueComment() {

			return "";

		}

		public String ruePattern() {

			return "";

		}

		public String rueOriginalDbColumnName() {

			return "rue";

		}

		public String ville;

		public String getVille() {
			return this.ville;
		}

		public Boolean villeIsNullable() {
			return true;
		}

		public Boolean villeIsKey() {
			return false;
		}

		public Integer villeLength() {
			return 50;
		}

		public Integer villePrecision() {
			return 0;
		}

		public String villeDefault() {

			return null;

		}

		public String villeComment() {

			return "";

		}

		public String villePattern() {

			return "";

		}

		public String villeOriginalDbColumnName() {

			return "ville";

		}

		public String code_postal;

		public String getCode_postal() {
			return this.code_postal;
		}

		public Boolean code_postalIsNullable() {
			return true;
		}

		public Boolean code_postalIsKey() {
			return false;
		}

		public Integer code_postalLength() {
			return 5;
		}

		public Integer code_postalPrecision() {
			return 0;
		}

		public String code_postalDefault() {

			return null;

		}

		public String code_postalComment() {

			return "";

		}

		public String code_postalPattern() {

			return "";

		}

		public String code_postalOriginalDbColumnName() {

			return "code_postal";

		}

		public String pays;

		public String getPays() {
			return this.pays;
		}

		public Boolean paysIsNullable() {
			return true;
		}

		public Boolean paysIsKey() {
			return false;
		}

		public Integer paysLength() {
			return 30;
		}

		public Integer paysPrecision() {
			return 0;
		}

		public String paysDefault() {

			return null;

		}

		public String paysComment() {

			return "";

		}

		public String paysPattern() {

			return "";

		}

		public String paysOriginalDbColumnName() {

			return "pays";

		}

		public Double latitude;

		public Double getLatitude() {
			return this.latitude;
		}

		public Boolean latitudeIsNullable() {
			return true;
		}

		public Boolean latitudeIsKey() {
			return false;
		}

		public Integer latitudeLength() {
			return null;
		}

		public Integer latitudePrecision() {
			return 0;
		}

		public String latitudeDefault() {

			return null;

		}

		public String latitudeComment() {

			return "";

		}

		public String latitudePattern() {

			return "";

		}

		public String latitudeOriginalDbColumnName() {

			return "latitude";

		}

		public Double longitude;

		public Double getLongitude() {
			return this.longitude;
		}

		public Boolean longitudeIsNullable() {
			return true;
		}

		public Boolean longitudeIsKey() {
			return false;
		}

		public Integer longitudeLength() {
			return null;
		}

		public Integer longitudePrecision() {
			return 0;
		}

		public String longitudeDefault() {

			return null;

		}

		public String longitudeComment() {

			return "";

		}

		public String longitudePattern() {

			return "";

		}

		public String longitudeOriginalDbColumnName() {

			return "longitude";

		}

		public Boolean actif;

		public Boolean getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.personne_id == null) ? 0 : this.personne_id.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final AdressesStruct other = (AdressesStruct) obj;

			if (this.personne_id == null) {
				if (other.personne_id != null)
					return false;

			} else if (!this.personne_id.equals(other.personne_id))

				return false;

			return true;
		}

		public void copyDataTo(AdressesStruct other) {

			other.id = this.id;
			other.personne_id = this.personne_id;
			other.numero = this.numero;
			other.rue = this.rue;
			other.ville = this.ville;
			other.code_postal = this.code_postal;
			other.pays = this.pays;
			other.latitude = this.latitude;
			other.longitude = this.longitude;
			other.actif = this.actif;

		}

		public void copyKeysDataTo(AdressesStruct other) {

			other.personne_id = this.personne_id;

		}

		private Integer readInteger(DataInputStream dis, ObjectInputStream ois) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			Integer intReturn;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = unmarshaller.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.personne_id = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.personne_id = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.personne_id, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.personne_id, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.id = readInteger(dis, ois);

				this.numero = readInteger(dis, ois);

				this.rue = readString(dis, ois);

				this.ville = readString(dis, ois);

				this.code_postal = readString(dis, ois);

				this.pays = readString(dis, ois);

				length = dis.readByte();
				if (length == -1) {
					this.latitude = null;
				} else {
					this.latitude = dis.readDouble();
				}

				length = dis.readByte();
				if (length == -1) {
					this.longitude = null;
				} else {
					this.longitude = dis.readDouble();
				}

				length = dis.readByte();
				if (length == -1) {
					this.actif = null;
				} else {
					this.actif = dis.readBoolean();
				}

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.id = readInteger(dis, objectIn);

				this.numero = readInteger(dis, objectIn);

				this.rue = readString(dis, objectIn);

				this.ville = readString(dis, objectIn);

				this.code_postal = readString(dis, objectIn);

				this.pays = readString(dis, objectIn);

				length = objectIn.readByte();
				if (length == -1) {
					this.latitude = null;
				} else {
					this.latitude = objectIn.readDouble();
				}

				length = objectIn.readByte();
				if (length == -1) {
					this.longitude = null;
				} else {
					this.longitude = objectIn.readDouble();
				}

				length = objectIn.readByte();
				if (length == -1) {
					this.actif = null;
				} else {
					this.actif = objectIn.readBoolean();
				}

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				writeInteger(this.id, dos, oos);

				writeInteger(this.numero, dos, oos);

				writeString(this.rue, dos, oos);

				writeString(this.ville, dos, oos);

				writeString(this.code_postal, dos, oos);

				writeString(this.pays, dos, oos);

				if (this.latitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.latitude);
				}

				if (this.longitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.longitude);
				}

				if (this.actif == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif);
				}

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				writeInteger(this.id, dos, objectOut);

				writeInteger(this.numero, dos, objectOut);

				writeString(this.rue, dos, objectOut);

				writeString(this.ville, dos, objectOut);

				writeString(this.code_postal, dos, objectOut);

				writeString(this.pays, dos, objectOut);

				if (this.latitude == null) {
					objectOut.writeByte(-1);
				} else {
					objectOut.writeByte(0);
					objectOut.writeDouble(this.latitude);
				}

				if (this.longitude == null) {
					objectOut.writeByte(-1);
				} else {
					objectOut.writeByte(0);
					objectOut.writeDouble(this.longitude);
				}

				if (this.actif == null) {
					objectOut.writeByte(-1);
				} else {
					objectOut.writeByte(0);
					objectOut.writeBoolean(this.actif);
				}

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",personne_id=" + String.valueOf(personne_id));
			sb.append(",numero=" + String.valueOf(numero));
			sb.append(",rue=" + rue);
			sb.append(",ville=" + ville);
			sb.append(",code_postal=" + code_postal);
			sb.append(",pays=" + pays);
			sb.append(",latitude=" + String.valueOf(latitude));
			sb.append(",longitude=" + String.valueOf(longitude));
			sb.append(",actif=" + String.valueOf(actif));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(AdressesStruct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.personne_id, other.personne_id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row8Struct implements routines.system.IPersistableRow<row8Struct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public Integer id;

		public Integer getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return true;
		}

		public Integer idLength() {
			return 11;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public Integer personne_id;

		public Integer getPersonne_id() {
			return this.personne_id;
		}

		public Boolean personne_idIsNullable() {
			return true;
		}

		public Boolean personne_idIsKey() {
			return false;
		}

		public Integer personne_idLength() {
			return 11;
		}

		public Integer personne_idPrecision() {
			return 0;
		}

		public String personne_idDefault() {

			return null;

		}

		public String personne_idComment() {

			return "";

		}

		public String personne_idPattern() {

			return "";

		}

		public String personne_idOriginalDbColumnName() {

			return "personne_id";

		}

		public Integer numero;

		public Integer getNumero() {
			return this.numero;
		}

		public Boolean numeroIsNullable() {
			return true;
		}

		public Boolean numeroIsKey() {
			return false;
		}

		public Integer numeroLength() {
			return 11;
		}

		public Integer numeroPrecision() {
			return 0;
		}

		public String numeroDefault() {

			return null;

		}

		public String numeroComment() {

			return "";

		}

		public String numeroPattern() {

			return "";

		}

		public String numeroOriginalDbColumnName() {

			return "numero";

		}

		public String rue;

		public String getRue() {
			return this.rue;
		}

		public Boolean rueIsNullable() {
			return true;
		}

		public Boolean rueIsKey() {
			return false;
		}

		public Integer rueLength() {
			return 50;
		}

		public Integer ruePrecision() {
			return 0;
		}

		public String rueDefault() {

			return null;

		}

		public String rueComment() {

			return "";

		}

		public String ruePattern() {

			return "";

		}

		public String rueOriginalDbColumnName() {

			return "rue";

		}

		public String ville;

		public String getVille() {
			return this.ville;
		}

		public Boolean villeIsNullable() {
			return true;
		}

		public Boolean villeIsKey() {
			return false;
		}

		public Integer villeLength() {
			return 50;
		}

		public Integer villePrecision() {
			return 0;
		}

		public String villeDefault() {

			return null;

		}

		public String villeComment() {

			return "";

		}

		public String villePattern() {

			return "";

		}

		public String villeOriginalDbColumnName() {

			return "ville";

		}

		public String code_postal;

		public String getCode_postal() {
			return this.code_postal;
		}

		public Boolean code_postalIsNullable() {
			return true;
		}

		public Boolean code_postalIsKey() {
			return false;
		}

		public Integer code_postalLength() {
			return 5;
		}

		public Integer code_postalPrecision() {
			return 0;
		}

		public String code_postalDefault() {

			return null;

		}

		public String code_postalComment() {

			return "";

		}

		public String code_postalPattern() {

			return "";

		}

		public String code_postalOriginalDbColumnName() {

			return "code_postal";

		}

		public String pays;

		public String getPays() {
			return this.pays;
		}

		public Boolean paysIsNullable() {
			return true;
		}

		public Boolean paysIsKey() {
			return false;
		}

		public Integer paysLength() {
			return 30;
		}

		public Integer paysPrecision() {
			return 0;
		}

		public String paysDefault() {

			return null;

		}

		public String paysComment() {

			return "";

		}

		public String paysPattern() {

			return "";

		}

		public String paysOriginalDbColumnName() {

			return "pays";

		}

		public Double latitude;

		public Double getLatitude() {
			return this.latitude;
		}

		public Boolean latitudeIsNullable() {
			return true;
		}

		public Boolean latitudeIsKey() {
			return false;
		}

		public Integer latitudeLength() {
			return null;
		}

		public Integer latitudePrecision() {
			return 0;
		}

		public String latitudeDefault() {

			return null;

		}

		public String latitudeComment() {

			return "";

		}

		public String latitudePattern() {

			return "";

		}

		public String latitudeOriginalDbColumnName() {

			return "latitude";

		}

		public Double longitude;

		public Double getLongitude() {
			return this.longitude;
		}

		public Boolean longitudeIsNullable() {
			return true;
		}

		public Boolean longitudeIsKey() {
			return false;
		}

		public Integer longitudeLength() {
			return null;
		}

		public Integer longitudePrecision() {
			return 0;
		}

		public String longitudeDefault() {

			return null;

		}

		public String longitudeComment() {

			return "";

		}

		public String longitudePattern() {

			return "";

		}

		public String longitudeOriginalDbColumnName() {

			return "longitude";

		}

		public Boolean actif;

		public Boolean getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.id == null) ? 0 : this.id.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row8Struct other = (row8Struct) obj;

			if (this.id == null) {
				if (other.id != null)
					return false;

			} else if (!this.id.equals(other.id))

				return false;

			return true;
		}

		public void copyDataTo(row8Struct other) {

			other.id = this.id;
			other.personne_id = this.personne_id;
			other.numero = this.numero;
			other.rue = this.rue;
			other.ville = this.ville;
			other.code_postal = this.code_postal;
			other.pays = this.pays;
			other.latitude = this.latitude;
			other.longitude = this.longitude;
			other.actif = this.actif;

		}

		public void copyKeysDataTo(row8Struct other) {

			other.id = this.id;

		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readInteger(dis);

					this.personne_id = readInteger(dis);

					this.numero = readInteger(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.latitude = null;
					} else {
						this.latitude = dis.readDouble();
					}

					length = dis.readByte();
					if (length == -1) {
						this.longitude = null;
					} else {
						this.longitude = dis.readDouble();
					}

					length = dis.readByte();
					if (length == -1) {
						this.actif = null;
					} else {
						this.actif = dis.readBoolean();
					}

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readInteger(dis);

					this.personne_id = readInteger(dis);

					this.numero = readInteger(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.latitude = null;
					} else {
						this.latitude = dis.readDouble();
					}

					length = dis.readByte();
					if (length == -1) {
						this.longitude = null;
					} else {
						this.longitude = dis.readDouble();
					}

					length = dis.readByte();
					if (length == -1) {
						this.actif = null;
					} else {
						this.actif = dis.readBoolean();
					}

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.id, dos);

				// Integer

				writeInteger(this.personne_id, dos);

				// Integer

				writeInteger(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// Double

				if (this.latitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.latitude);
				}

				// Double

				if (this.longitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.longitude);
				}

				// Boolean

				if (this.actif == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif);
				}

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.id, dos);

				// Integer

				writeInteger(this.personne_id, dos);

				// Integer

				writeInteger(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// Double

				if (this.latitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.latitude);
				}

				// Double

				if (this.longitude == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeDouble(this.longitude);
				}

				// Boolean

				if (this.actif == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.actif);
				}

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",personne_id=" + String.valueOf(personne_id));
			sb.append(",numero=" + String.valueOf(numero));
			sb.append(",rue=" + rue);
			sb.append(",ville=" + ville);
			sb.append(",code_postal=" + code_postal);
			sb.append(",pays=" + pays);
			sb.append(",latitude=" + String.valueOf(latitude));
			sb.append(",longitude=" + String.valueOf(longitude));
			sb.append(",actif=" + String.valueOf(actif));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row8Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row9Struct implements routines.system.IPersistableRow<row9Struct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public String id;

		public String getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return true;
		}

		public Integer idLength() {
			return null;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public String personne_id;

		public String getPersonne_id() {
			return this.personne_id;
		}

		public Boolean personne_idIsNullable() {
			return true;
		}

		public Boolean personne_idIsKey() {
			return false;
		}

		public Integer personne_idLength() {
			return null;
		}

		public Integer personne_idPrecision() {
			return 0;
		}

		public String personne_idDefault() {

			return null;

		}

		public String personne_idComment() {

			return "";

		}

		public String personne_idPattern() {

			return "";

		}

		public String personne_idOriginalDbColumnName() {

			return "personne_id";

		}

		public String numero;

		public String getNumero() {
			return this.numero;
		}

		public Boolean numeroIsNullable() {
			return true;
		}

		public Boolean numeroIsKey() {
			return false;
		}

		public Integer numeroLength() {
			return null;
		}

		public Integer numeroPrecision() {
			return 0;
		}

		public String numeroDefault() {

			return null;

		}

		public String numeroComment() {

			return "";

		}

		public String numeroPattern() {

			return "";

		}

		public String numeroOriginalDbColumnName() {

			return "numero";

		}

		public String rue;

		public String getRue() {
			return this.rue;
		}

		public Boolean rueIsNullable() {
			return true;
		}

		public Boolean rueIsKey() {
			return false;
		}

		public Integer rueLength() {
			return null;
		}

		public Integer ruePrecision() {
			return 0;
		}

		public String rueDefault() {

			return null;

		}

		public String rueComment() {

			return "";

		}

		public String ruePattern() {

			return "";

		}

		public String rueOriginalDbColumnName() {

			return "rue";

		}

		public String ville;

		public String getVille() {
			return this.ville;
		}

		public Boolean villeIsNullable() {
			return true;
		}

		public Boolean villeIsKey() {
			return false;
		}

		public Integer villeLength() {
			return null;
		}

		public Integer villePrecision() {
			return 0;
		}

		public String villeDefault() {

			return null;

		}

		public String villeComment() {

			return "";

		}

		public String villePattern() {

			return "";

		}

		public String villeOriginalDbColumnName() {

			return "ville";

		}

		public String code_postal;

		public String getCode_postal() {
			return this.code_postal;
		}

		public Boolean code_postalIsNullable() {
			return true;
		}

		public Boolean code_postalIsKey() {
			return false;
		}

		public Integer code_postalLength() {
			return null;
		}

		public Integer code_postalPrecision() {
			return 0;
		}

		public String code_postalDefault() {

			return null;

		}

		public String code_postalComment() {

			return "";

		}

		public String code_postalPattern() {

			return "";

		}

		public String code_postalOriginalDbColumnName() {

			return "code_postal";

		}

		public String pays;

		public String getPays() {
			return this.pays;
		}

		public Boolean paysIsNullable() {
			return true;
		}

		public Boolean paysIsKey() {
			return false;
		}

		public Integer paysLength() {
			return null;
		}

		public Integer paysPrecision() {
			return 0;
		}

		public String paysDefault() {

			return null;

		}

		public String paysComment() {

			return "";

		}

		public String paysPattern() {

			return "";

		}

		public String paysOriginalDbColumnName() {

			return "pays";

		}

		public String latitude;

		public String getLatitude() {
			return this.latitude;
		}

		public Boolean latitudeIsNullable() {
			return true;
		}

		public Boolean latitudeIsKey() {
			return false;
		}

		public Integer latitudeLength() {
			return null;
		}

		public Integer latitudePrecision() {
			return 0;
		}

		public String latitudeDefault() {

			return null;

		}

		public String latitudeComment() {

			return "";

		}

		public String latitudePattern() {

			return "";

		}

		public String latitudeOriginalDbColumnName() {

			return "latitude";

		}

		public String longitude;

		public String getLongitude() {
			return this.longitude;
		}

		public Boolean longitudeIsNullable() {
			return true;
		}

		public Boolean longitudeIsKey() {
			return false;
		}

		public Integer longitudeLength() {
			return null;
		}

		public Integer longitudePrecision() {
			return 0;
		}

		public String longitudeDefault() {

			return null;

		}

		public String longitudeComment() {

			return "";

		}

		public String longitudePattern() {

			return "";

		}

		public String longitudeOriginalDbColumnName() {

			return "longitude";

		}

		public String actif;

		public String getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.id == null) ? 0 : this.id.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row9Struct other = (row9Struct) obj;

			if (this.id == null) {
				if (other.id != null)
					return false;

			} else if (!this.id.equals(other.id))

				return false;

			return true;
		}

		public void copyDataTo(row9Struct other) {

			other.id = this.id;
			other.personne_id = this.personne_id;
			other.numero = this.numero;
			other.rue = this.rue;
			other.ville = this.ville;
			other.code_postal = this.code_postal;
			other.pays = this.pays;
			other.latitude = this.latitude;
			other.longitude = this.longitude;
			other.actif = this.actif;

		}

		public void copyKeysDataTo(row9Struct other) {

			other.id = this.id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.personne_id = readString(dis);

					this.numero = readString(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					this.latitude = readString(dis);

					this.longitude = readString(dis);

					this.actif = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.personne_id = readString(dis);

					this.numero = readString(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					this.latitude = readString(dis);

					this.longitude = readString(dis);

					this.actif = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.personne_id, dos);

				// String

				writeString(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// String

				writeString(this.latitude, dos);

				// String

				writeString(this.longitude, dos);

				// String

				writeString(this.actif, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.personne_id, dos);

				// String

				writeString(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// String

				writeString(this.latitude, dos);

				// String

				writeString(this.longitude, dos);

				// String

				writeString(this.actif, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + id);
			sb.append(",personne_id=" + personne_id);
			sb.append(",numero=" + numero);
			sb.append(",rue=" + rue);
			sb.append(",ville=" + ville);
			sb.append(",code_postal=" + code_postal);
			sb.append(",pays=" + pays);
			sb.append(",latitude=" + latitude);
			sb.append(",longitude=" + longitude);
			sb.append(",actif=" + actif);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row9Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row4Struct implements routines.system.IPersistableRow<row4Struct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public String id;

		public String getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return true;
		}

		public Integer idLength() {
			return null;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public String personne_id;

		public String getPersonne_id() {
			return this.personne_id;
		}

		public Boolean personne_idIsNullable() {
			return true;
		}

		public Boolean personne_idIsKey() {
			return false;
		}

		public Integer personne_idLength() {
			return null;
		}

		public Integer personne_idPrecision() {
			return 0;
		}

		public String personne_idDefault() {

			return null;

		}

		public String personne_idComment() {

			return "";

		}

		public String personne_idPattern() {

			return "";

		}

		public String personne_idOriginalDbColumnName() {

			return "personne_id";

		}

		public String numero;

		public String getNumero() {
			return this.numero;
		}

		public Boolean numeroIsNullable() {
			return true;
		}

		public Boolean numeroIsKey() {
			return false;
		}

		public Integer numeroLength() {
			return null;
		}

		public Integer numeroPrecision() {
			return 0;
		}

		public String numeroDefault() {

			return null;

		}

		public String numeroComment() {

			return "";

		}

		public String numeroPattern() {

			return "";

		}

		public String numeroOriginalDbColumnName() {

			return "numero";

		}

		public String rue;

		public String getRue() {
			return this.rue;
		}

		public Boolean rueIsNullable() {
			return true;
		}

		public Boolean rueIsKey() {
			return false;
		}

		public Integer rueLength() {
			return null;
		}

		public Integer ruePrecision() {
			return 0;
		}

		public String rueDefault() {

			return null;

		}

		public String rueComment() {

			return "";

		}

		public String ruePattern() {

			return "";

		}

		public String rueOriginalDbColumnName() {

			return "rue";

		}

		public String ville;

		public String getVille() {
			return this.ville;
		}

		public Boolean villeIsNullable() {
			return true;
		}

		public Boolean villeIsKey() {
			return false;
		}

		public Integer villeLength() {
			return null;
		}

		public Integer villePrecision() {
			return 0;
		}

		public String villeDefault() {

			return null;

		}

		public String villeComment() {

			return "";

		}

		public String villePattern() {

			return "";

		}

		public String villeOriginalDbColumnName() {

			return "ville";

		}

		public String code_postal;

		public String getCode_postal() {
			return this.code_postal;
		}

		public Boolean code_postalIsNullable() {
			return true;
		}

		public Boolean code_postalIsKey() {
			return false;
		}

		public Integer code_postalLength() {
			return null;
		}

		public Integer code_postalPrecision() {
			return 0;
		}

		public String code_postalDefault() {

			return null;

		}

		public String code_postalComment() {

			return "";

		}

		public String code_postalPattern() {

			return "";

		}

		public String code_postalOriginalDbColumnName() {

			return "code_postal";

		}

		public String pays;

		public String getPays() {
			return this.pays;
		}

		public Boolean paysIsNullable() {
			return true;
		}

		public Boolean paysIsKey() {
			return false;
		}

		public Integer paysLength() {
			return null;
		}

		public Integer paysPrecision() {
			return 0;
		}

		public String paysDefault() {

			return null;

		}

		public String paysComment() {

			return "";

		}

		public String paysPattern() {

			return "";

		}

		public String paysOriginalDbColumnName() {

			return "pays";

		}

		public String latitude;

		public String getLatitude() {
			return this.latitude;
		}

		public Boolean latitudeIsNullable() {
			return true;
		}

		public Boolean latitudeIsKey() {
			return false;
		}

		public Integer latitudeLength() {
			return null;
		}

		public Integer latitudePrecision() {
			return 0;
		}

		public String latitudeDefault() {

			return null;

		}

		public String latitudeComment() {

			return "";

		}

		public String latitudePattern() {

			return "";

		}

		public String latitudeOriginalDbColumnName() {

			return "latitude";

		}

		public String longitude;

		public String getLongitude() {
			return this.longitude;
		}

		public Boolean longitudeIsNullable() {
			return true;
		}

		public Boolean longitudeIsKey() {
			return false;
		}

		public Integer longitudeLength() {
			return null;
		}

		public Integer longitudePrecision() {
			return 0;
		}

		public String longitudeDefault() {

			return null;

		}

		public String longitudeComment() {

			return "";

		}

		public String longitudePattern() {

			return "";

		}

		public String longitudeOriginalDbColumnName() {

			return "longitude";

		}

		public String actif;

		public String getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.id == null) ? 0 : this.id.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row4Struct other = (row4Struct) obj;

			if (this.id == null) {
				if (other.id != null)
					return false;

			} else if (!this.id.equals(other.id))

				return false;

			return true;
		}

		public void copyDataTo(row4Struct other) {

			other.id = this.id;
			other.personne_id = this.personne_id;
			other.numero = this.numero;
			other.rue = this.rue;
			other.ville = this.ville;
			other.code_postal = this.code_postal;
			other.pays = this.pays;
			other.latitude = this.latitude;
			other.longitude = this.longitude;
			other.actif = this.actif;

		}

		public void copyKeysDataTo(row4Struct other) {

			other.id = this.id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.personne_id = readString(dis);

					this.numero = readString(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					this.latitude = readString(dis);

					this.longitude = readString(dis);

					this.actif = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.personne_id = readString(dis);

					this.numero = readString(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					this.latitude = readString(dis);

					this.longitude = readString(dis);

					this.actif = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.personne_id, dos);

				// String

				writeString(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// String

				writeString(this.latitude, dos);

				// String

				writeString(this.longitude, dos);

				// String

				writeString(this.actif, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.personne_id, dos);

				// String

				writeString(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// String

				writeString(this.latitude, dos);

				// String

				writeString(this.longitude, dos);

				// String

				writeString(this.actif, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + id);
			sb.append(",personne_id=" + personne_id);
			sb.append(",numero=" + numero);
			sb.append(",rue=" + rue);
			sb.append(",ville=" + ville);
			sb.append(",code_postal=" + code_postal);
			sb.append(",pays=" + pays);
			sb.append(",latitude=" + latitude);
			sb.append(",longitude=" + longitude);
			sb.append(",actif=" + actif);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row4Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row2Struct implements routines.system.IPersistableRow<row2Struct> {
		final static byte[] commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		static byte[] commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public String id;

		public String getId() {
			return this.id;
		}

		public Boolean idIsNullable() {
			return true;
		}

		public Boolean idIsKey() {
			return true;
		}

		public Integer idLength() {
			return null;
		}

		public Integer idPrecision() {
			return 0;
		}

		public String idDefault() {

			return null;

		}

		public String idComment() {

			return "";

		}

		public String idPattern() {

			return "";

		}

		public String idOriginalDbColumnName() {

			return "id";

		}

		public String personne_id;

		public String getPersonne_id() {
			return this.personne_id;
		}

		public Boolean personne_idIsNullable() {
			return true;
		}

		public Boolean personne_idIsKey() {
			return false;
		}

		public Integer personne_idLength() {
			return null;
		}

		public Integer personne_idPrecision() {
			return 0;
		}

		public String personne_idDefault() {

			return null;

		}

		public String personne_idComment() {

			return "";

		}

		public String personne_idPattern() {

			return "";

		}

		public String personne_idOriginalDbColumnName() {

			return "personne_id";

		}

		public String numero;

		public String getNumero() {
			return this.numero;
		}

		public Boolean numeroIsNullable() {
			return true;
		}

		public Boolean numeroIsKey() {
			return false;
		}

		public Integer numeroLength() {
			return null;
		}

		public Integer numeroPrecision() {
			return 0;
		}

		public String numeroDefault() {

			return null;

		}

		public String numeroComment() {

			return "";

		}

		public String numeroPattern() {

			return "";

		}

		public String numeroOriginalDbColumnName() {

			return "numero";

		}

		public String rue;

		public String getRue() {
			return this.rue;
		}

		public Boolean rueIsNullable() {
			return true;
		}

		public Boolean rueIsKey() {
			return false;
		}

		public Integer rueLength() {
			return null;
		}

		public Integer ruePrecision() {
			return 0;
		}

		public String rueDefault() {

			return null;

		}

		public String rueComment() {

			return "";

		}

		public String ruePattern() {

			return "";

		}

		public String rueOriginalDbColumnName() {

			return "rue";

		}

		public String ville;

		public String getVille() {
			return this.ville;
		}

		public Boolean villeIsNullable() {
			return true;
		}

		public Boolean villeIsKey() {
			return false;
		}

		public Integer villeLength() {
			return null;
		}

		public Integer villePrecision() {
			return 0;
		}

		public String villeDefault() {

			return null;

		}

		public String villeComment() {

			return "";

		}

		public String villePattern() {

			return "";

		}

		public String villeOriginalDbColumnName() {

			return "ville";

		}

		public String code_postal;

		public String getCode_postal() {
			return this.code_postal;
		}

		public Boolean code_postalIsNullable() {
			return true;
		}

		public Boolean code_postalIsKey() {
			return false;
		}

		public Integer code_postalLength() {
			return null;
		}

		public Integer code_postalPrecision() {
			return 0;
		}

		public String code_postalDefault() {

			return null;

		}

		public String code_postalComment() {

			return "";

		}

		public String code_postalPattern() {

			return "";

		}

		public String code_postalOriginalDbColumnName() {

			return "code_postal";

		}

		public String pays;

		public String getPays() {
			return this.pays;
		}

		public Boolean paysIsNullable() {
			return true;
		}

		public Boolean paysIsKey() {
			return false;
		}

		public Integer paysLength() {
			return null;
		}

		public Integer paysPrecision() {
			return 0;
		}

		public String paysDefault() {

			return null;

		}

		public String paysComment() {

			return "";

		}

		public String paysPattern() {

			return "";

		}

		public String paysOriginalDbColumnName() {

			return "pays";

		}

		public String latitude;

		public String getLatitude() {
			return this.latitude;
		}

		public Boolean latitudeIsNullable() {
			return true;
		}

		public Boolean latitudeIsKey() {
			return false;
		}

		public Integer latitudeLength() {
			return null;
		}

		public Integer latitudePrecision() {
			return 0;
		}

		public String latitudeDefault() {

			return null;

		}

		public String latitudeComment() {

			return "";

		}

		public String latitudePattern() {

			return "";

		}

		public String latitudeOriginalDbColumnName() {

			return "latitude";

		}

		public String longitude;

		public String getLongitude() {
			return this.longitude;
		}

		public Boolean longitudeIsNullable() {
			return true;
		}

		public Boolean longitudeIsKey() {
			return false;
		}

		public Integer longitudeLength() {
			return null;
		}

		public Integer longitudePrecision() {
			return 0;
		}

		public String longitudeDefault() {

			return null;

		}

		public String longitudeComment() {

			return "";

		}

		public String longitudePattern() {

			return "";

		}

		public String longitudeOriginalDbColumnName() {

			return "longitude";

		}

		public String actif;

		public String getActif() {
			return this.actif;
		}

		public Boolean actifIsNullable() {
			return true;
		}

		public Boolean actifIsKey() {
			return false;
		}

		public Integer actifLength() {
			return null;
		}

		public Integer actifPrecision() {
			return 0;
		}

		public String actifDefault() {

			return null;

		}

		public String actifComment() {

			return "";

		}

		public String actifPattern() {

			return "";

		}

		public String actifOriginalDbColumnName() {

			return "actif";

		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.id == null) ? 0 : this.id.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row2Struct other = (row2Struct) obj;

			if (this.id == null) {
				if (other.id != null)
					return false;

			} else if (!this.id.equals(other.id))

				return false;

			return true;
		}

		public void copyDataTo(row2Struct other) {

			other.id = this.id;
			other.personne_id = this.personne_id;
			other.numero = this.numero;
			other.rue = this.rue;
			other.ville = this.ville;
			other.code_postal = this.code_postal;
			other.pays = this.pays;
			other.latitude = this.latitude;
			other.longitude = this.longitude;
			other.actif = this.actif;

		}

		public void copyKeysDataTo(row2Struct other) {

			other.id = this.id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length) {
					if (length < 1024 && commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck.length == 0) {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[1024];
					} else {
						commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length);
				strReturn = new String(commonByteArray_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck, 0, length,
						utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.personne_id = readString(dis);

					this.numero = readString(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					this.latitude = readString(dis);

					this.longitude = readString(dis);

					this.actif = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_CONTROLE_DE_SCHEMA_tSchemaComplianceCheck) {

				try {

					int length = 0;

					this.id = readString(dis);

					this.personne_id = readString(dis);

					this.numero = readString(dis);

					this.rue = readString(dis);

					this.ville = readString(dis);

					this.code_postal = readString(dis);

					this.pays = readString(dis);

					this.latitude = readString(dis);

					this.longitude = readString(dis);

					this.actif = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.personne_id, dos);

				// String

				writeString(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// String

				writeString(this.latitude, dos);

				// String

				writeString(this.longitude, dos);

				// String

				writeString(this.actif, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.id, dos);

				// String

				writeString(this.personne_id, dos);

				// String

				writeString(this.numero, dos);

				// String

				writeString(this.rue, dos);

				// String

				writeString(this.ville, dos);

				// String

				writeString(this.code_postal, dos);

				// String

				writeString(this.pays, dos);

				// String

				writeString(this.latitude, dos);

				// String

				writeString(this.longitude, dos);

				// String

				writeString(this.actif, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + id);
			sb.append(",personne_id=" + personne_id);
			sb.append(",numero=" + numero);
			sb.append(",rue=" + rue);
			sb.append(",ville=" + ville);
			sb.append(",code_postal=" + code_postal);
			sb.append(",pays=" + pays);
			sb.append(",latitude=" + latitude);
			sb.append(",longitude=" + longitude);
			sb.append(",actif=" + actif);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row2Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tFileInputDelimited_2Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputDelimited_2_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		String cLabel = null;
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row2Struct row2 = new row2Struct();
				row2Struct row4 = row2;
				row9Struct row9 = new row9Struct();
				row8Struct row8 = new row8Struct();
				row8Struct Adresses = row8;

				/**
				 * [tAdvancedHash_Adresses begin ] start
				 */

				ok_Hash.put("tAdvancedHash_Adresses", false);
				start_Hash.put("tAdvancedHash_Adresses", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_Adresses";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "Adresses");
				}

				int tos_count_tAdvancedHash_Adresses = 0;

				// connection name:Adresses
				// source node:tLogRow_5 - inputs:(row8) outputs:(Adresses,Adresses) | target
				// node:tAdvancedHash_Adresses - inputs:(Adresses) outputs:()
				// linked node: tMap_1 - inputs:(Personnes,Adresses) outputs:(OUT)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_Adresses = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.ALL_MATCHES;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<AdressesStruct> tHash_Lookup_Adresses = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<AdressesStruct>getLookup(matchingModeEnum_Adresses);

				globalMap.put("tHash_Lookup_Adresses", tHash_Lookup_Adresses);

				/**
				 * [tAdvancedHash_Adresses begin ] stop
				 */

				/**
				 * [tLogRow_5 begin ] start
				 */

				ok_Hash.put("tLogRow_5", false);
				start_Hash.put("tLogRow_5", System.currentTimeMillis());

				currentComponent = "tLogRow_5";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row8");
				}

				int tos_count_tLogRow_5 = 0;

				/**
				 * [tLogRow_5 begin ] stop
				 */

				/**
				 * [tConvertType_2 begin ] start
				 */

				ok_Hash.put("tConvertType_2", false);
				start_Hash.put("tConvertType_2", System.currentTimeMillis());

				currentComponent = "tConvertType_2";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row9");
				}

				int tos_count_tConvertType_2 = 0;

				int nb_line_tConvertType_2 = 0;

				/**
				 * [tConvertType_2 begin ] stop
				 */

				/**
				 * [tSchemaComplianceCheck_2 begin ] start
				 */

				ok_Hash.put("tSchemaComplianceCheck_2", false);
				start_Hash.put("tSchemaComplianceCheck_2", System.currentTimeMillis());

				currentComponent = "tSchemaComplianceCheck_2";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row4");
				}

				int tos_count_tSchemaComplianceCheck_2 = 0;

				class RowSetValueUtil_tSchemaComplianceCheck_2 {

					boolean ifPassedThrough = true;
					int errorCodeThrough = 0;
					String errorMessageThrough = "";
					int resultErrorCodeThrough = 0;
					String resultErrorMessageThrough = "";
					String tmpContentThrough = null;

					boolean ifPassed = true;
					int errorCode = 0;
					String errorMessage = "";

					void handleBigdecimalPrecision(String data, int iPrecision, int maxLength) {
						// number of digits before the decimal point(ignoring frontend zeroes)
						int len1 = 0;
						int len2 = 0;
						ifPassed = true;
						errorCode = 0;
						errorMessage = "";
						if (data.startsWith("-")) {
							data = data.substring(1);
						}
						data = org.apache.commons.lang.StringUtils.stripStart(data, "0");

						if (data.indexOf(".") >= 0) {
							len1 = data.indexOf(".");
							data = org.apache.commons.lang.StringUtils.stripEnd(data, "0");
							len2 = data.length() - (len1 + 1);
						} else {
							len1 = data.length();
						}

						if (iPrecision < len2) {
							ifPassed = false;
							errorCode += 8;
							errorMessage += "|precision Non-matches";
						} else if (maxLength < len1 + iPrecision) {
							ifPassed = false;
							errorCode += 8;
							errorMessage += "|invalid Length setting is unsuitable for Precision";
						}
					}

					int handleErrorCode(int errorCode, int resultErrorCode) {
						if (errorCode > 0) {
							if (resultErrorCode > 0) {
								resultErrorCode = 16;
							} else {
								resultErrorCode = errorCode;
							}
						}
						return resultErrorCode;
					}

					String handleErrorMessage(String errorMessage, String resultErrorMessage, String columnLabel) {
						if (errorMessage.length() > 0) {
							if (resultErrorMessage.length() > 0) {
								resultErrorMessage += ";" + errorMessage.replaceFirst("\\|", columnLabel);
							} else {
								resultErrorMessage = errorMessage.replaceFirst("\\|", columnLabel);
							}
						}
						return resultErrorMessage;
					}

					void reset() {
						ifPassedThrough = true;
						errorCodeThrough = 0;
						errorMessageThrough = "";
						resultErrorCodeThrough = 0;
						resultErrorMessageThrough = "";
						tmpContentThrough = null;

						ifPassed = true;
						errorCode = 0;
						errorMessage = "";
					}

					void setRowValue_0(row2Struct row4) {
						try {
							if (row4.id != null && (!"".equals(row4.id))) {
								Integer tester_tSchemaComplianceCheck_2 = Integer.valueOf(row4.id);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row4.id != null && (!"".equals(row4.id))) {
							tmpContentThrough = row4.id.toString();
							if (tmpContentThrough.length() > 11) {

								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"id:");
						errorMessageThrough = "";
						try {
							if (row4.personne_id != null && (!"".equals(row4.personne_id))) {
								Integer tester_tSchemaComplianceCheck_2 = Integer.valueOf(row4.personne_id);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row4.personne_id != null && (!"".equals(row4.personne_id))) {
							tmpContentThrough = row4.personne_id.toString();
							if (tmpContentThrough.length() > 11) {

								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"personne_id:");
						errorMessageThrough = "";
						try {
							if (row4.numero != null && (!"".equals(row4.numero))) {
								Integer tester_tSchemaComplianceCheck_2 = Integer.valueOf(row4.numero);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row4.numero != null && (!"".equals(row4.numero))) {
							tmpContentThrough = row4.numero.toString();
							if (tmpContentThrough.length() > 11) {

								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"numero:");
						errorMessageThrough = "";
						try {
							if (row4.rue != null && (!"".equals(row4.rue))) {
								String tester_tSchemaComplianceCheck_2 = String.valueOf(row4.rue);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row4.rue != null && (!"".equals(row4.rue))) {
							if (row4.rue.length() > 50) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"rue:");
						errorMessageThrough = "";
						try {
							if (row4.ville != null && (!"".equals(row4.ville))) {
								String tester_tSchemaComplianceCheck_2 = String.valueOf(row4.ville);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row4.ville != null && (!"".equals(row4.ville))) {
							if (row4.ville.length() > 50) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"ville:");
						errorMessageThrough = "";
						try {
							if (row4.code_postal != null && (!"".equals(row4.code_postal))) {
								String tester_tSchemaComplianceCheck_2 = String.valueOf(row4.code_postal);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row4.code_postal != null && (!"".equals(row4.code_postal))) {
							if (row4.code_postal.length() > 5) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"code_postal:");
						errorMessageThrough = "";
						try {
							if (row4.pays != null && (!"".equals(row4.pays))) {
								String tester_tSchemaComplianceCheck_2 = String.valueOf(row4.pays);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						if (row4.pays != null && (!"".equals(row4.pays))) {
							if (row4.pays.length() > 30) {
								ifPassedThrough = false;
								errorCodeThrough += 8;
								errorMessageThrough += "|exceed max length";
							}
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"pays:");
						errorMessageThrough = "";
						try {
							if (row4.latitude != null && (!"".equals(row4.latitude))) {
								Double tester_tSchemaComplianceCheck_2 = Double.valueOf(row4.latitude);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"latitude:");
						errorMessageThrough = "";
						try {
							if (row4.longitude != null && (!"".equals(row4.longitude))) {
								Double tester_tSchemaComplianceCheck_2 = Double.valueOf(row4.longitude);
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"longitude:");
						errorMessageThrough = "";
						try {
							if (row4.actif != null && (!"".equals(row4.actif))) {
								if (!("true".equals(row4.actif) || "false".equals(row4.actif))) {
									throw new java.lang.Exception("Wrong Boolean type!");
								}
							}
						} catch (java.lang.Exception e) {
							globalMap.put("tSchemaComplianceCheck_2_ERROR_MESSAGE", e.getMessage());
							ifPassedThrough = false;
							errorCodeThrough += 2;
							errorMessageThrough += "|wrong type";
						}
						resultErrorCodeThrough = handleErrorCode(errorCodeThrough, resultErrorCodeThrough);
						errorCodeThrough = 0;
						resultErrorMessageThrough = handleErrorMessage(errorMessageThrough, resultErrorMessageThrough,
								"actif:");
						errorMessageThrough = "";
					}
				}
				RowSetValueUtil_tSchemaComplianceCheck_2 rsvUtil_tSchemaComplianceCheck_2 = new RowSetValueUtil_tSchemaComplianceCheck_2();

				/**
				 * [tSchemaComplianceCheck_2 begin ] stop
				 */

				/**
				 * [tLogRow_2 begin ] start
				 */

				ok_Hash.put("tLogRow_2", false);
				start_Hash.put("tLogRow_2", System.currentTimeMillis());

				currentComponent = "tLogRow_2";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row2");
				}

				int tos_count_tLogRow_2 = 0;

				/**
				 * [tLogRow_2 begin ] stop
				 */

				/**
				 * [tFileInputDelimited_2 begin ] start
				 */

				ok_Hash.put("tFileInputDelimited_2", false);
				start_Hash.put("tFileInputDelimited_2", System.currentTimeMillis());

				currentComponent = "tFileInputDelimited_2";

				int tos_count_tFileInputDelimited_2 = 0;

				final routines.system.RowState rowstate_tFileInputDelimited_2 = new routines.system.RowState();

				int nb_line_tFileInputDelimited_2 = 0;
				org.talend.fileprocess.FileInputDelimited fid_tFileInputDelimited_2 = null;
				int limit_tFileInputDelimited_2 = -1;
				try {

					Object filename_tFileInputDelimited_2 = context.sCheminFichierAdressesIN;
					if (filename_tFileInputDelimited_2 instanceof java.io.InputStream) {

						int footer_value_tFileInputDelimited_2 = 0, random_value_tFileInputDelimited_2 = -1;
						if (footer_value_tFileInputDelimited_2 > 0 || random_value_tFileInputDelimited_2 > 0) {
							throw new java.lang.Exception(
									"When the input source is a stream,footer and random shouldn't be bigger than 0.");
						}

					}
					try {
						fid_tFileInputDelimited_2 = new org.talend.fileprocess.FileInputDelimited(
								context.sCheminFichierAdressesIN, "UTF-8", ";", "\n", true, 1, 0,
								limit_tFileInputDelimited_2, -1, false);
					} catch (java.lang.Exception e) {
						globalMap.put("tFileInputDelimited_2_ERROR_MESSAGE", e.getMessage());

						System.err.println(e.getMessage());

					}

					while (fid_tFileInputDelimited_2 != null && fid_tFileInputDelimited_2.nextRecord()) {
						rowstate_tFileInputDelimited_2.reset();

						row2 = null;

						boolean whetherReject_tFileInputDelimited_2 = false;
						row2 = new row2Struct();
						try {

							int columnIndexWithD_tFileInputDelimited_2 = 0;

							columnIndexWithD_tFileInputDelimited_2 = 0;

							row2.id = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							columnIndexWithD_tFileInputDelimited_2 = 1;

							row2.personne_id = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							columnIndexWithD_tFileInputDelimited_2 = 2;

							row2.numero = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							columnIndexWithD_tFileInputDelimited_2 = 3;

							row2.rue = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							columnIndexWithD_tFileInputDelimited_2 = 4;

							row2.ville = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							columnIndexWithD_tFileInputDelimited_2 = 5;

							row2.code_postal = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							columnIndexWithD_tFileInputDelimited_2 = 6;

							row2.pays = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							columnIndexWithD_tFileInputDelimited_2 = 7;

							row2.latitude = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							columnIndexWithD_tFileInputDelimited_2 = 8;

							row2.longitude = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							columnIndexWithD_tFileInputDelimited_2 = 9;

							row2.actif = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							if (rowstate_tFileInputDelimited_2.getException() != null) {
								throw rowstate_tFileInputDelimited_2.getException();
							}

						} catch (java.lang.Exception e) {
							globalMap.put("tFileInputDelimited_2_ERROR_MESSAGE", e.getMessage());
							whetherReject_tFileInputDelimited_2 = true;

							System.err.println(e.getMessage());
							row2 = null;

						}

						/**
						 * [tFileInputDelimited_2 begin ] stop
						 */

						/**
						 * [tFileInputDelimited_2 main ] start
						 */

						currentComponent = "tFileInputDelimited_2";

						tos_count_tFileInputDelimited_2++;

						/**
						 * [tFileInputDelimited_2 main ] stop
						 */

						/**
						 * [tFileInputDelimited_2 process_data_begin ] start
						 */

						currentComponent = "tFileInputDelimited_2";

						/**
						 * [tFileInputDelimited_2 process_data_begin ] stop
						 */
// Start of branch "row2"
						if (row2 != null) {

							/**
							 * [tLogRow_2 main ] start
							 */

							currentComponent = "tLogRow_2";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row2"

								);
							}

							row4 = row2;

							tos_count_tLogRow_2++;

							/**
							 * [tLogRow_2 main ] stop
							 */

							/**
							 * [tLogRow_2 process_data_begin ] start
							 */

							currentComponent = "tLogRow_2";

							/**
							 * [tLogRow_2 process_data_begin ] stop
							 */

							/**
							 * [tSchemaComplianceCheck_2 main ] start
							 */

							currentComponent = "tSchemaComplianceCheck_2";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row4"

								);
							}

							row9 = null;
							rsvUtil_tSchemaComplianceCheck_2.setRowValue_0(row4);
							if (rsvUtil_tSchemaComplianceCheck_2.ifPassedThrough) {
								row9 = new row9Struct();
								row9.id = row4.id;
								row9.personne_id = row4.personne_id;
								row9.numero = row4.numero;
								row9.rue = row4.rue;
								row9.ville = row4.ville;
								row9.code_postal = row4.code_postal;
								row9.pays = row4.pays;
								row9.latitude = row4.latitude;
								row9.longitude = row4.longitude;
								row9.actif = row4.actif;
							}
							rsvUtil_tSchemaComplianceCheck_2.reset();

							tos_count_tSchemaComplianceCheck_2++;

							/**
							 * [tSchemaComplianceCheck_2 main ] stop
							 */

							/**
							 * [tSchemaComplianceCheck_2 process_data_begin ] start
							 */

							currentComponent = "tSchemaComplianceCheck_2";

							/**
							 * [tSchemaComplianceCheck_2 process_data_begin ] stop
							 */
// Start of branch "row9"
							if (row9 != null) {

								/**
								 * [tConvertType_2 main ] start
								 */

								currentComponent = "tConvertType_2";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "row9"

									);
								}

								row8 = new row8Struct();
								boolean bHasError_tConvertType_2 = false;
								try {
									if ("".equals(row9.id)) {
										row9.id = null;
									}
									row8.id = TypeConvert.String2Integer(row9.id);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row9.personne_id)) {
										row9.personne_id = null;
									}
									row8.personne_id = TypeConvert.String2Integer(row9.personne_id);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row9.numero)) {
										row9.numero = null;
									}
									row8.numero = TypeConvert.String2Integer(row9.numero);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row9.rue)) {
										row9.rue = null;
									}
									row8.rue = TypeConvert.String2String(row9.rue);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row9.ville)) {
										row9.ville = null;
									}
									row8.ville = TypeConvert.String2String(row9.ville);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row9.code_postal)) {
										row9.code_postal = null;
									}
									row8.code_postal = TypeConvert.String2String(row9.code_postal);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row9.pays)) {
										row9.pays = null;
									}
									row8.pays = TypeConvert.String2String(row9.pays);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row9.latitude)) {
										row9.latitude = null;
									}
									row8.latitude = TypeConvert.String2Double(row9.latitude);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row9.longitude)) {
										row9.longitude = null;
									}
									row8.longitude = TypeConvert.String2Double(row9.longitude);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								try {
									if ("".equals(row9.actif)) {
										row9.actif = null;
									}
									row8.actif = TypeConvert.String2Boolean(row9.actif);
								} catch (java.lang.Exception e) {
									globalMap.put("tConvertType_2_ERROR_MESSAGE", e.getMessage());
									bHasError_tConvertType_2 = true;
									System.err.println(e.getMessage());
								}
								if (bHasError_tConvertType_2) {
									row8 = null;
								}

								nb_line_tConvertType_2++;

								tos_count_tConvertType_2++;

								/**
								 * [tConvertType_2 main ] stop
								 */

								/**
								 * [tConvertType_2 process_data_begin ] start
								 */

								currentComponent = "tConvertType_2";

								/**
								 * [tConvertType_2 process_data_begin ] stop
								 */
// Start of branch "row8"
								if (row8 != null) {

									/**
									 * [tLogRow_5 main ] start
									 */

									currentComponent = "tLogRow_5";

									if (execStat) {
										runStat.updateStatOnConnection(iterateId, 1, 1

												, "row8"

										);
									}

									Adresses = row8;

									tos_count_tLogRow_5++;

									/**
									 * [tLogRow_5 main ] stop
									 */

									/**
									 * [tLogRow_5 process_data_begin ] start
									 */

									currentComponent = "tLogRow_5";

									/**
									 * [tLogRow_5 process_data_begin ] stop
									 */

									/**
									 * [tAdvancedHash_Adresses main ] start
									 */

									currentComponent = "tAdvancedHash_Adresses";

									if (execStat) {
										runStat.updateStatOnConnection(iterateId, 1, 1

												, "Adresses"

										);
									}

									AdressesStruct Adresses_HashRow = new AdressesStruct();

									Adresses_HashRow.id = Adresses.id;

									Adresses_HashRow.personne_id = Adresses.personne_id;

									Adresses_HashRow.numero = Adresses.numero;

									Adresses_HashRow.rue = Adresses.rue;

									Adresses_HashRow.ville = Adresses.ville;

									Adresses_HashRow.code_postal = Adresses.code_postal;

									Adresses_HashRow.pays = Adresses.pays;

									Adresses_HashRow.latitude = Adresses.latitude;

									Adresses_HashRow.longitude = Adresses.longitude;

									Adresses_HashRow.actif = Adresses.actif;

									tHash_Lookup_Adresses.put(Adresses_HashRow);

									tos_count_tAdvancedHash_Adresses++;

									/**
									 * [tAdvancedHash_Adresses main ] stop
									 */

									/**
									 * [tAdvancedHash_Adresses process_data_begin ] start
									 */

									currentComponent = "tAdvancedHash_Adresses";

									/**
									 * [tAdvancedHash_Adresses process_data_begin ] stop
									 */

									/**
									 * [tAdvancedHash_Adresses process_data_end ] start
									 */

									currentComponent = "tAdvancedHash_Adresses";

									/**
									 * [tAdvancedHash_Adresses process_data_end ] stop
									 */

									/**
									 * [tLogRow_5 process_data_end ] start
									 */

									currentComponent = "tLogRow_5";

									/**
									 * [tLogRow_5 process_data_end ] stop
									 */

								} // End of branch "row8"

								/**
								 * [tConvertType_2 process_data_end ] start
								 */

								currentComponent = "tConvertType_2";

								/**
								 * [tConvertType_2 process_data_end ] stop
								 */

							} // End of branch "row9"

							/**
							 * [tSchemaComplianceCheck_2 process_data_end ] start
							 */

							currentComponent = "tSchemaComplianceCheck_2";

							/**
							 * [tSchemaComplianceCheck_2 process_data_end ] stop
							 */

							/**
							 * [tLogRow_2 process_data_end ] start
							 */

							currentComponent = "tLogRow_2";

							/**
							 * [tLogRow_2 process_data_end ] stop
							 */

						} // End of branch "row2"

						/**
						 * [tFileInputDelimited_2 process_data_end ] start
						 */

						currentComponent = "tFileInputDelimited_2";

						/**
						 * [tFileInputDelimited_2 process_data_end ] stop
						 */

						/**
						 * [tFileInputDelimited_2 end ] start
						 */

						currentComponent = "tFileInputDelimited_2";

					}
				} finally {
					if (!((Object) (context.sCheminFichierAdressesIN) instanceof java.io.InputStream)) {
						if (fid_tFileInputDelimited_2 != null) {
							fid_tFileInputDelimited_2.close();
						}
					}
					if (fid_tFileInputDelimited_2 != null) {
						globalMap.put("tFileInputDelimited_2_NB_LINE", fid_tFileInputDelimited_2.getRowNumber());

					}
				}

				ok_Hash.put("tFileInputDelimited_2", true);
				end_Hash.put("tFileInputDelimited_2", System.currentTimeMillis());

				/**
				 * [tFileInputDelimited_2 end ] stop
				 */

				/**
				 * [tLogRow_2 end ] start
				 */

				currentComponent = "tLogRow_2";

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row2");
				}

				ok_Hash.put("tLogRow_2", true);
				end_Hash.put("tLogRow_2", System.currentTimeMillis());

				/**
				 * [tLogRow_2 end ] stop
				 */

				/**
				 * [tSchemaComplianceCheck_2 end ] start
				 */

				currentComponent = "tSchemaComplianceCheck_2";

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row4");
				}

				ok_Hash.put("tSchemaComplianceCheck_2", true);
				end_Hash.put("tSchemaComplianceCheck_2", System.currentTimeMillis());

				/**
				 * [tSchemaComplianceCheck_2 end ] stop
				 */

				/**
				 * [tConvertType_2 end ] start
				 */

				currentComponent = "tConvertType_2";

				globalMap.put("tConvertType_2_NB_LINE", nb_line_tConvertType_2);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row9");
				}

				ok_Hash.put("tConvertType_2", true);
				end_Hash.put("tConvertType_2", System.currentTimeMillis());

				/**
				 * [tConvertType_2 end ] stop
				 */

				/**
				 * [tLogRow_5 end ] start
				 */

				currentComponent = "tLogRow_5";

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row8");
				}

				ok_Hash.put("tLogRow_5", true);
				end_Hash.put("tLogRow_5", System.currentTimeMillis());

				/**
				 * [tLogRow_5 end ] stop
				 */

				/**
				 * [tAdvancedHash_Adresses end ] start
				 */

				currentComponent = "tAdvancedHash_Adresses";

				tHash_Lookup_Adresses.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "Adresses");
				}

				ok_Hash.put("tAdvancedHash_Adresses", true);
				end_Hash.put("tAdvancedHash_Adresses", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_Adresses end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, cLabel, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tFileInputDelimited_2 finally ] start
				 */

				currentComponent = "tFileInputDelimited_2";

				/**
				 * [tFileInputDelimited_2 finally ] stop
				 */

				/**
				 * [tLogRow_2 finally ] start
				 */

				currentComponent = "tLogRow_2";

				/**
				 * [tLogRow_2 finally ] stop
				 */

				/**
				 * [tSchemaComplianceCheck_2 finally ] start
				 */

				currentComponent = "tSchemaComplianceCheck_2";

				/**
				 * [tSchemaComplianceCheck_2 finally ] stop
				 */

				/**
				 * [tConvertType_2 finally ] start
				 */

				currentComponent = "tConvertType_2";

				/**
				 * [tConvertType_2 finally ] stop
				 */

				/**
				 * [tLogRow_5 finally ] start
				 */

				currentComponent = "tLogRow_5";

				/**
				 * [tLogRow_5 finally ] stop
				 */

				/**
				 * [tAdvancedHash_Adresses finally ] start
				 */

				currentComponent = "tAdvancedHash_Adresses";

				/**
				 * [tAdvancedHash_Adresses finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputDelimited_2_SUBPROCESS_STATE", 1);
	}

	public void tJava_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tJava_1_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		String cLabel = null;
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				/**
				 * [tJava_1 begin ] start
				 */

				ok_Hash.put("tJava_1", false);
				start_Hash.put("tJava_1", System.currentTimeMillis());

				currentComponent = "tJava_1";

				int tos_count_tJava_1 = 0;

//Modifiez le repertoire au besoin
				context.sCheminDossierTravail = "C:/Travaux/BMData/tSchemaComplianceCheck";

//Si true, active les logs, sinon les desactive
				context.bDebug = true;

//Fichier personnes.csv
				context.sCheminFichierPersonnesIN = context.sCheminDossierTravail + "/" + context.sDossierIN + "/"
						+ context.sFichierPersonnes;

//Fichier adresses.csv
				context.sCheminFichierAdressesIN = context.sCheminDossierTravail + "/" + context.sDossierIN + "/"
						+ context.sFichierAdresses;

				if (context.bDebug) {

					System.out.println("[DEBUG] - sCheminDossierTravail : " + context.sCheminDossierTravail);
					System.out.println("[DEBUG] - sDossierIN : " + context.sDossierIN);
					System.out.println("[DEBUG] - sFichierPersonnes : " + context.sFichierPersonnes);
					System.out.println("[DEBUG] - sFichierAdresses : " + context.sFichierAdresses);

					System.out.println("[DEBUG] - sCheminFichierPersonnesIN : " + context.sCheminFichierPersonnesIN);
					System.out.println("[DEBUG] - sCheminFichierAdressesIN : " + context.sCheminFichierAdressesIN);

				}

				/**
				 * [tJava_1 begin ] stop
				 */

				/**
				 * [tJava_1 main ] start
				 */

				currentComponent = "tJava_1";

				tos_count_tJava_1++;

				/**
				 * [tJava_1 main ] stop
				 */

				/**
				 * [tJava_1 process_data_begin ] start
				 */

				currentComponent = "tJava_1";

				/**
				 * [tJava_1 process_data_begin ] stop
				 */

				/**
				 * [tJava_1 process_data_end ] start
				 */

				currentComponent = "tJava_1";

				/**
				 * [tJava_1 process_data_end ] stop
				 */

				/**
				 * [tJava_1 end ] start
				 */

				currentComponent = "tJava_1";

				ok_Hash.put("tJava_1", true);
				end_Hash.put("tJava_1", System.currentTimeMillis());

				/**
				 * [tJava_1 end ] stop
				 */
			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, cLabel, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tJava_1 finally ] start
				 */

				currentComponent = "tJava_1";

				/**
				 * [tJava_1 finally ] stop
				 */
			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tJava_1_SUBPROCESS_STATE", 1);
	}

	public void tPrejob_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tPrejob_1_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		String cLabel = null;
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				/**
				 * [tPrejob_1 begin ] start
				 */

				ok_Hash.put("tPrejob_1", false);
				start_Hash.put("tPrejob_1", System.currentTimeMillis());

				currentComponent = "tPrejob_1";

				int tos_count_tPrejob_1 = 0;

				/**
				 * [tPrejob_1 begin ] stop
				 */

				/**
				 * [tPrejob_1 main ] start
				 */

				currentComponent = "tPrejob_1";

				tos_count_tPrejob_1++;

				/**
				 * [tPrejob_1 main ] stop
				 */

				/**
				 * [tPrejob_1 process_data_begin ] start
				 */

				currentComponent = "tPrejob_1";

				/**
				 * [tPrejob_1 process_data_begin ] stop
				 */

				/**
				 * [tPrejob_1 process_data_end ] start
				 */

				currentComponent = "tPrejob_1";

				/**
				 * [tPrejob_1 process_data_end ] stop
				 */

				/**
				 * [tPrejob_1 end ] start
				 */

				currentComponent = "tPrejob_1";

				ok_Hash.put("tPrejob_1", true);
				end_Hash.put("tPrejob_1", System.currentTimeMillis());

				if (execStat) {
					runStat.updateStatOnConnection("OnComponentOk1", 0, "ok");
				}
				tJava_1Process(globalMap);

				/**
				 * [tPrejob_1 end ] stop
				 */
			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, cLabel, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tPrejob_1 finally ] start
				 */

				currentComponent = "tPrejob_1";

				/**
				 * [tPrejob_1 finally ] stop
				 */
			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tPrejob_1_SUBPROCESS_STATE", 1);
	}

	public String resuming_logs_dir_path = null;
	public String resuming_checkpoint_path = null;
	public String parent_part_launcher = null;
	private String resumeEntryMethodName = null;
	private boolean globalResumeTicket = false;

	public boolean watch = false;
	// portStats is null, it means don't execute the statistics
	public Integer portStats = null;
	public int portTraces = 4334;
	public String clientHost;
	public String defaultClientHost = "localhost";
	public String contextStr = "Default";
	public boolean isDefaultContext = true;
	public String pid = "0";
	public String rootPid = null;
	public String fatherPid = null;
	public String fatherNode = null;
	public long startTime = 0;
	public boolean isChildJob = false;
	public String log4jLevel = "";

	private boolean enableLogStash;

	private boolean execStat = true;

	private ThreadLocal<java.util.Map<String, String>> threadLocal = new ThreadLocal<java.util.Map<String, String>>() {
		protected java.util.Map<String, String> initialValue() {
			java.util.Map<String, String> threadRunResultMap = new java.util.HashMap<String, String>();
			threadRunResultMap.put("errorCode", null);
			threadRunResultMap.put("status", "");
			return threadRunResultMap;
		};
	};

	protected PropertiesWithType context_param = new PropertiesWithType();
	public java.util.Map<String, Object> parentContextMap = new java.util.HashMap<String, Object>();

	public String status = "";

	private final static java.util.Properties jobInfo = new java.util.Properties();
	private final static java.util.Map<String, String> mdcInfo = new java.util.HashMap<>();
	private final static java.util.concurrent.atomic.AtomicLong subJobPidCounter = new java.util.concurrent.atomic.AtomicLong();

	public static void main(String[] args) {
		final tSchemaComplianceCheck tSchemaComplianceCheckClass = new tSchemaComplianceCheck();

		int exitCode = tSchemaComplianceCheckClass.runJobInTOS(args);

		System.exit(exitCode);
	}

	private void getjobInfo() {
		final String TEMPLATE_PATH = "src/main/templates/jobInfo_template.properties";
		final String BUILD_PATH = "../jobInfo.properties";
		final String path = this.getClass().getResource("").getPath();
		if (path.lastIndexOf("target") > 0) {
			final java.io.File templateFile = new java.io.File(
					path.substring(0, path.lastIndexOf("target")).concat(TEMPLATE_PATH));
			if (templateFile.exists()) {
				readJobInfo(templateFile);
				return;
			}
		}
		readJobInfo(new java.io.File(BUILD_PATH));
	}

	private void readJobInfo(java.io.File jobInfoFile) {

		if (jobInfoFile.exists()) {
			try (java.io.InputStream is = new java.io.FileInputStream(jobInfoFile)) {
				jobInfo.load(is);
			} catch (IOException e) {

			}
		}
	}

	public String[][] runJob(String[] args) {

		int exitCode = runJobInTOS(args);
		String[][] bufferValue = new String[][] { { Integer.toString(exitCode) } };

		return bufferValue;
	}

	public boolean hastBufferOutputComponent() {
		boolean hastBufferOutput = false;

		return hastBufferOutput;
	}

	public int runJobInTOS(String[] args) {
		// reset status
		status = "";

		String lastStr = "";
		for (String arg : args) {
			if (arg.equalsIgnoreCase("--context_param")) {
				lastStr = arg;
			} else if (lastStr.equals("")) {
				evalParam(arg);
			} else {
				evalParam(lastStr + " " + arg);
				lastStr = "";
			}
		}
		enableLogStash = "true".equalsIgnoreCase(System.getProperty("audit.enabled"));

		if (clientHost == null) {
			clientHost = defaultClientHost;
		}

		if (pid == null || "0".equals(pid)) {
			pid = TalendString.getAsciiRandomString(6);
		}

		if (rootPid == null) {
			rootPid = pid;
		}

		if (fatherPid == null) {
			fatherPid = pid;
		} else {
			isChildJob = true;
		}

		if (portStats != null) {
			// portStats = -1; //for testing
			if (portStats < 0 || portStats > 65535) {
				// issue:10869, the portStats is invalid, so this client socket can't open
				System.err.println("The statistics socket port " + portStats + " is invalid.");
				execStat = false;
			}
		} else {
			execStat = false;
		}
		boolean inOSGi = routines.system.BundleUtils.inOSGi();

		try {
			java.util.Dictionary<String, Object> jobProperties = null;
			if (inOSGi) {
				jobProperties = routines.system.BundleUtils.getJobProperties(jobName);

				if (jobProperties != null && jobProperties.get("context") != null) {
					contextStr = (String) jobProperties.get("context");
				}
			}
			// call job/subjob with an existing context, like: --context=production. if
			// without this parameter, there will use the default context instead.
			java.io.InputStream inContext = tSchemaComplianceCheck.class.getClassLoader().getResourceAsStream(
					"controle_de_schema/tschemacompliancecheck_0_1/contexts/" + contextStr + ".properties");
			if (inContext == null) {
				inContext = tSchemaComplianceCheck.class.getClassLoader()
						.getResourceAsStream("config/contexts/" + contextStr + ".properties");
			}
			if (inContext != null) {
				try {
					// defaultProps is in order to keep the original context value
					if (context != null && context.isEmpty()) {
						defaultProps.load(inContext);
						if (inOSGi && jobProperties != null) {
							java.util.Enumeration<String> keys = jobProperties.keys();
							while (keys.hasMoreElements()) {
								String propKey = keys.nextElement();
								if (defaultProps.containsKey(propKey)) {
									defaultProps.put(propKey, (String) jobProperties.get(propKey));
								}
							}
						}
						context = new ContextProperties(defaultProps);
					}
				} finally {
					inContext.close();
				}
			} else if (!isDefaultContext) {
				// print info and job continue to run, for case: context_param is not empty.
				System.err.println("Could not find the context " + contextStr);
			}

			if (!context_param.isEmpty()) {
				context.putAll(context_param);
				// set types for params from parentJobs
				for (Object key : context_param.keySet()) {
					String context_key = key.toString();
					String context_type = context_param.getContextType(context_key);
					context.setContextType(context_key, context_type);

				}
			}
			class ContextProcessing {
				private void processContext_0() {
					context.setContextType("sCheminDossierTravail", "id_String");
					if (context.getStringValue("sCheminDossierTravail") == null) {
						context.sCheminDossierTravail = null;
					} else {
						context.sCheminDossierTravail = (String) context.getProperty("sCheminDossierTravail");
					}
					context.setContextType("sDossierIN", "id_String");
					if (context.getStringValue("sDossierIN") == null) {
						context.sDossierIN = null;
					} else {
						context.sDossierIN = (String) context.getProperty("sDossierIN");
					}
					context.setContextType("sDossierOUT", "id_String");
					if (context.getStringValue("sDossierOUT") == null) {
						context.sDossierOUT = null;
					} else {
						context.sDossierOUT = (String) context.getProperty("sDossierOUT");
					}
					context.setContextType("sFichierPersonnes", "id_String");
					if (context.getStringValue("sFichierPersonnes") == null) {
						context.sFichierPersonnes = null;
					} else {
						context.sFichierPersonnes = (String) context.getProperty("sFichierPersonnes");
					}
					context.setContextType("sFichierAdresses", "id_String");
					if (context.getStringValue("sFichierAdresses") == null) {
						context.sFichierAdresses = null;
					} else {
						context.sFichierAdresses = (String) context.getProperty("sFichierAdresses");
					}
					context.setContextType("sCheminFichierPersonnesIN", "id_String");
					if (context.getStringValue("sCheminFichierPersonnesIN") == null) {
						context.sCheminFichierPersonnesIN = null;
					} else {
						context.sCheminFichierPersonnesIN = (String) context.getProperty("sCheminFichierPersonnesIN");
					}
					context.setContextType("sCheminFichierAdressesIN", "id_String");
					if (context.getStringValue("sCheminFichierAdressesIN") == null) {
						context.sCheminFichierAdressesIN = null;
					} else {
						context.sCheminFichierAdressesIN = (String) context.getProperty("sCheminFichierAdressesIN");
					}
					context.setContextType("bDebug", "id_Boolean");
					if (context.getStringValue("bDebug") == null) {
						context.bDebug = null;
					} else {
						try {
							context.bDebug = routines.system.ParserUtils.parseTo_Boolean(context.getProperty("bDebug"));
						} catch (NumberFormatException e) {
							System.err.println(String.format("Null value will be used for context parameter %s: %s",
									"bDebug", e.getMessage()));
							context.bDebug = null;
						}
					}
				}

				public void processAllContext() {
					processContext_0();
				}
			}

			new ContextProcessing().processAllContext();
		} catch (java.io.IOException ie) {
			System.err.println("Could not load context " + contextStr);
			ie.printStackTrace();
		}

		// get context value from parent directly
		if (parentContextMap != null && !parentContextMap.isEmpty()) {
			if (parentContextMap.containsKey("sCheminDossierTravail")) {
				context.sCheminDossierTravail = (String) parentContextMap.get("sCheminDossierTravail");
			}
			if (parentContextMap.containsKey("sDossierIN")) {
				context.sDossierIN = (String) parentContextMap.get("sDossierIN");
			}
			if (parentContextMap.containsKey("sDossierOUT")) {
				context.sDossierOUT = (String) parentContextMap.get("sDossierOUT");
			}
			if (parentContextMap.containsKey("sFichierPersonnes")) {
				context.sFichierPersonnes = (String) parentContextMap.get("sFichierPersonnes");
			}
			if (parentContextMap.containsKey("sFichierAdresses")) {
				context.sFichierAdresses = (String) parentContextMap.get("sFichierAdresses");
			}
			if (parentContextMap.containsKey("sCheminFichierPersonnesIN")) {
				context.sCheminFichierPersonnesIN = (String) parentContextMap.get("sCheminFichierPersonnesIN");
			}
			if (parentContextMap.containsKey("sCheminFichierAdressesIN")) {
				context.sCheminFichierAdressesIN = (String) parentContextMap.get("sCheminFichierAdressesIN");
			}
			if (parentContextMap.containsKey("bDebug")) {
				context.bDebug = (Boolean) parentContextMap.get("bDebug");
			}
		}

		// Resume: init the resumeUtil
		resumeEntryMethodName = ResumeUtil.getResumeEntryMethodName(resuming_checkpoint_path);
		resumeUtil = new ResumeUtil(resuming_logs_dir_path, isChildJob, rootPid);
		resumeUtil.initCommonInfo(pid, rootPid, fatherPid, projectName, jobName, contextStr, jobVersion);

		List<String> parametersToEncrypt = new java.util.ArrayList<String>();
		// Resume: jobStart
		resumeUtil.addLog("JOB_STARTED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "",
				"", "", "", "", resumeUtil.convertToJsonText(context, ContextProperties.class, parametersToEncrypt));

		if (execStat) {
			try {
				runStat.openSocket(!isChildJob);
				runStat.setAllPID(rootPid, fatherPid, pid, jobName);
				runStat.startThreadStat(clientHost, portStats);
				runStat.updateStatOnJob(RunStat.JOBSTART, fatherNode);
			} catch (java.io.IOException ioException) {
				ioException.printStackTrace();
			}
		}

		java.util.concurrent.ConcurrentHashMap<Object, Object> concurrentHashMap = new java.util.concurrent.ConcurrentHashMap<Object, Object>();
		globalMap.put("concurrentHashMap", concurrentHashMap);

		long startUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		long endUsedMemory = 0;
		long end = 0;

		startTime = System.currentTimeMillis();

		this.globalResumeTicket = true;// to run tPreJob

		try {
			errorCode = null;
			tPrejob_1Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tPrejob_1) {
			globalMap.put("tPrejob_1_SUBPROCESS_STATE", -1);

			e_tPrejob_1.printStackTrace();

		}

		this.globalResumeTicket = false;// to run others jobs

		try {
			errorCode = null;
			tFileInputDelimited_1Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tFileInputDelimited_1) {
			globalMap.put("tFileInputDelimited_1_SUBPROCESS_STATE", -1);

			e_tFileInputDelimited_1.printStackTrace();

		}

		this.globalResumeTicket = true;// to run tPostJob

		end = System.currentTimeMillis();

		if (watch) {
			System.out.println((end - startTime) + " milliseconds");
		}

		endUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		if (false) {
			System.out.println(
					(endUsedMemory - startUsedMemory) + " bytes memory increase when running : tSchemaComplianceCheck");
		}

		if (execStat) {
			runStat.updateStatOnJob(RunStat.JOBEND, fatherNode);
			runStat.stopThreadStat();
		}
		int returnCode = 0;

		if (errorCode == null) {
			returnCode = status != null && status.equals("failure") ? 1 : 0;
		} else {
			returnCode = errorCode.intValue();
		}
		resumeUtil.addLog("JOB_ENDED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "", "",
				"" + returnCode, "", "", "");
		resumeUtil.flush();

		return returnCode;

	}

	// only for OSGi env
	public void destroy() {

	}

	private java.util.Map<String, Object> getSharedConnections4REST() {
		java.util.Map<String, Object> connections = new java.util.HashMap<String, Object>();

		return connections;
	}

	private void evalParam(String arg) {
		if (arg.startsWith("--resuming_logs_dir_path")) {
			resuming_logs_dir_path = arg.substring(25);
		} else if (arg.startsWith("--resuming_checkpoint_path")) {
			resuming_checkpoint_path = arg.substring(27);
		} else if (arg.startsWith("--parent_part_launcher")) {
			parent_part_launcher = arg.substring(23);
		} else if (arg.startsWith("--watch")) {
			watch = true;
		} else if (arg.startsWith("--stat_port=")) {
			String portStatsStr = arg.substring(12);
			if (portStatsStr != null && !portStatsStr.equals("null")) {
				portStats = Integer.parseInt(portStatsStr);
			}
		} else if (arg.startsWith("--trace_port=")) {
			portTraces = Integer.parseInt(arg.substring(13));
		} else if (arg.startsWith("--client_host=")) {
			clientHost = arg.substring(14);
		} else if (arg.startsWith("--context=")) {
			contextStr = arg.substring(10);
			isDefaultContext = false;
		} else if (arg.startsWith("--father_pid=")) {
			fatherPid = arg.substring(13);
		} else if (arg.startsWith("--root_pid=")) {
			rootPid = arg.substring(11);
		} else if (arg.startsWith("--father_node=")) {
			fatherNode = arg.substring(14);
		} else if (arg.startsWith("--pid=")) {
			pid = arg.substring(6);
		} else if (arg.startsWith("--context_type")) {
			String keyValue = arg.substring(15);
			int index = -1;
			if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
				if (fatherPid == null) {
					context_param.setContextType(keyValue.substring(0, index),
							replaceEscapeChars(keyValue.substring(index + 1)));
				} else { // the subjob won't escape the especial chars
					context_param.setContextType(keyValue.substring(0, index), keyValue.substring(index + 1));
				}

			}
		} else if (arg.startsWith("--context_param")) {
			String keyValue = arg.substring(16);
			int index = -1;
			if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
				if (fatherPid == null) {
					context_param.put(keyValue.substring(0, index), replaceEscapeChars(keyValue.substring(index + 1)));
				} else { // the subjob won't escape the especial chars
					context_param.put(keyValue.substring(0, index), keyValue.substring(index + 1));
				}
			}
		} else if (arg.startsWith("-D")) {
			String keyValue = arg.substring(2);
			int index = -1;
			if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
				String key = keyValue.substring(0, index);
				String value = keyValue.substring(index + 1);
				System.setProperty(key, value);
			}
		} else if (arg.startsWith("--context_file")) {
			String keyValue = arg.substring(15);
			String filePath = new String(java.util.Base64.getDecoder().decode(keyValue));
			java.nio.file.Path contextFile = java.nio.file.Paths.get(filePath);
			try (java.io.BufferedReader reader = java.nio.file.Files.newBufferedReader(contextFile)) {
				String line;
				while ((line = reader.readLine()) != null) {
					int index = -1;
					if ((index = line.indexOf('=')) > -1) {
						if (line.startsWith("--context_param")) {
							if ("id_Password".equals(context_param.getContextType(line.substring(16, index)))) {
								context_param.put(line.substring(16, index),
										routines.system.PasswordEncryptUtil.decryptPassword(line.substring(index + 1)));
							} else {
								context_param.put(line.substring(16, index), line.substring(index + 1));
							}
						} else {// --context_type
							context_param.setContextType(line.substring(15, index), line.substring(index + 1));
						}
					}
				}
			} catch (java.io.IOException e) {
				System.err.println("Could not load the context file: " + filePath);
				e.printStackTrace();
			}
		} else if (arg.startsWith("--log4jLevel=")) {
			log4jLevel = arg.substring(13);
		} else if (arg.startsWith("--audit.enabled") && arg.contains("=")) {// for trunjob call
			final int equal = arg.indexOf('=');
			final String key = arg.substring("--".length(), equal);
			System.setProperty(key, arg.substring(equal + 1));
		}
	}

	private static final String NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY = "<TALEND_NULL>";

	private final String[][] escapeChars = { { "\\\\", "\\" }, { "\\n", "\n" }, { "\\'", "\'" }, { "\\r", "\r" },
			{ "\\f", "\f" }, { "\\b", "\b" }, { "\\t", "\t" } };

	private String replaceEscapeChars(String keyValue) {

		if (keyValue == null || ("").equals(keyValue.trim())) {
			return keyValue;
		}

		StringBuilder result = new StringBuilder();
		int currIndex = 0;
		while (currIndex < keyValue.length()) {
			int index = -1;
			// judege if the left string includes escape chars
			for (String[] strArray : escapeChars) {
				index = keyValue.indexOf(strArray[0], currIndex);
				if (index >= 0) {

					result.append(keyValue.substring(currIndex, index + strArray[0].length()).replace(strArray[0],
							strArray[1]));
					currIndex = index + strArray[0].length();
					break;
				}
			}
			// if the left string doesn't include escape chars, append the left into the
			// result
			if (index < 0) {
				result.append(keyValue.substring(currIndex));
				currIndex = currIndex + keyValue.length();
			}
		}

		return result.toString();
	}

	public Integer getErrorCode() {
		return errorCode;
	}

	public String getStatus() {
		return status;
	}

	ResumeUtil resumeUtil = null;
}
/************************************************************************************************
 * 406186 characters generated by Talaxie Open Studio for Data Integration on
 * the 8 janvier 2026 à 10:50:28 CET
 ************************************************************************************************/