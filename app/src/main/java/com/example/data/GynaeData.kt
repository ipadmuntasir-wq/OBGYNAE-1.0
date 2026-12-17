package com.example.data

object GynaeData {

    val topics: List<StudyTopic> = listOf(
        StudyTopic(
            id = "g1_abortion",
            number = 1,
            discipline = Discipline.GYNAECOLOGY,
            title = "Abortion, Recurrent Loss, Cervical Incompetence & D&C / MVA",
            subtitle = "Septic, Missed, Incomplete, Inevitable, DIC & Perforation Drills",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("g1_gr9", "GR9", "Septic Abortion", "Def, dx, mx"),
                BoxCard("g1_gr19", "GR19", "Septic Abortion", "Types, septic mx"),
                BoxCard("g1_gr21b", "GR21(b)", "Septic Abortion", "Organisms"),
                BoxCard("g1_gr56", "GR56", "Septic Abortion", "Endotoxic shock, how to reduce incidence in BD"),
                BoxCard("g1_g19", "G(19)", "Septic Abortion", "Foreign body 13 wks + fever + foul discharge"),
                BoxCard("g1_g30", "G(30)", "Septic Abortion", "Passage of fleshy mass + fever"),
                BoxCard("g1_gr16", "GR16", "Incomplete / Inevitable", "Clinical features & mx"),
                BoxCard("g1_gr40", "GR40", "Incomplete Abortion", "Min ix, def tx, complications"),
                BoxCard("g1_gr25", "GR25", "Abortion Types", "Types + incomplete mx"),
                BoxCard("g1_gr24", "GR24", "Threatened / Missed", "Differentiation & mx"),
                BoxCard("g1_gr45", "GR45", "Missed Abortion", "Clinical features & ix"),
                BoxCard("g1_gr49", "GR49", "Missed Abortion", "Missed at 9 wks"),
                BoxCard("g1_gr57", "GR57", "Inevitable Abortion", "Inevitable mx"),
                BoxCard("g1_g9a", "G(9)(a)", "Missed Abortion", "Missed 20 wks"),
                BoxCard("g1_g24", "G(24)", "Abortion Case", "Bleeding & pain workup"),
                BoxCard("g1_g50", "G(50)", "Abortion Case", "10 wks bleeding + pain"),
                BoxCard("g1_gr14", "GR14", "Recurrent Loss", "Habitual abortion + 8 wks cervical incompetence mx"),
                BoxCard("g1_gr22", "GR22", "Recurrent Loss", "Placental polyp, causes of abortion, cervical incompetence"),
                BoxCard("g1_gr50", "GR50", "D&C", "D&C complications"),
                BoxCard("g1_g52", "G(52)", "D&C", "D&C indications, complications, natural genital tract defence")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g1_q1",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Age of Viability & Abortion",
                    question = "What is abortion? After period of viability hole ki hobe?",
                    answer = "<28 wks = Abortion; >=28 wks = IUD / Stillbirth.",
                    batchTag = "29th-Arju/Munni",
                    examiners = listOf("Arju", "Munni")
                ),
                VivaQuestion(
                    id = "g1_q2",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "2nd Trimester Abortion Causes",
                    question = "2nd trimester e abortion er cause?",
                    answer = "Mainly Anatomical defect (cervical incompetence), uterine anomalies, infection, SLE/APS (must say in recurrent loss!).",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "Israt", "Arju")
                ),
                VivaQuestion(
                    id = "g1_q3",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Threatened vs Inevitable",
                    question = "Pregnant lady 12 wks with LAP & bleeding, dx/mx? Threatened & inevitable konta kemne bujhba? Inevitable er immediate mx, blood volume baranor jonno ki dei?",
                    answer = "Cervical os closed = Threatened; open = Inevitable. Blood volume: Crystalloid (NS/RL) + blood transfusion.",
                    batchTag = "29th-Munni/Ishrat",
                    examiners = listOf("Munni", "Israt")
                ),
                VivaQuestion(
                    id = "g1_q4",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Missed Abortion & Pathological Stages",
                    question = "Def, complication, ix, rx? Usually when diagnosed? Pathological stages? Incomplete niye asle ki korba?",
                    answer = "Usually diagnosed during routine ANC/USG. Pathological stages: Carneous mole / Blighted ovum / Maceration / Calcification (lithopedion). Incomplete: MVA (<=12 wks) or D&E&C.",
                    batchTag = "29th-Arju/Munni",
                    examiners = listOf("Arju", "Munni")
                ),
                VivaQuestion(
                    id = "g1_q5",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Misoprostol Routes",
                    question = "Misoprostol কোন কোন রুটে দেওয়া যায়?",
                    answer = "Oral, Sublingual, Vaginal, Rectal.",
                    batchTag = "29th-Ishrat/Munni",
                    examiners = listOf("Israt", "Munni")
                ),
                VivaQuestion(
                    id = "g1_q6",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "DIC in Missed Abortion / IUD",
                    question = "DIC kivabe hoy? Extrinsic pathway r factor? R kon kon case e DIC hoy? How to diagnose DIC?",
                    answer = "Dead fetus/placenta releases Tissue Thromboplastin (Factor III) -> activates Extrinsic pathway (Factor III + Factor VII) -> widespread fibrin clot -> consumes platelets & clotting factors -> secondary fibrinolysis -> bleeding. Other causes: Abruptio placentae, Amniotic fluid embolism, Septic abortion, Severe PE/HELLP. Ix: Low Platelets, High PT, High aPTT, Low Fibrinogen, High D-dimer/FDP.",
                    batchTag = "29th-Munni/Arju/Israt",
                    examiners = listOf("Munni", "Arju", "Israt"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g1_q7",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "MVA vs D&E&C",
                    question = "Incomplete abortion ix, tx, medical fail hole ki korba? MVA and D&C konta kokhon korba?",
                    answer = "MVA <=12 wks; D&E&C >12 wks or large retained products.",
                    batchTag = "30th-Israt/Munni",
                    examiners = listOf("Israt", "Munni")
                ),
                VivaQuestion(
                    id = "g1_q8",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "MVA Complications & Hypovolemic Shock / AKI",
                    question = "MVA complications / ki injury hobe? Ki dhoroner shock, hypovolemic shock type, AKI keno hoi, compensated shock er mechanism & C/F?",
                    answer = "MVA complications: Perforation, cervical tear, haemorrhage, incomplete evacuation, infection. Shock: Hypovolemic (haemorrhagic) -> low renal perfusion -> prerenal AKI -> ATN. Compensated shock: Sympathetic surge (high HR, peripheral vasoconstriction, normal BP initially).",
                    batchTag = "29th/30th-Israt/Munni",
                    examiners = listOf("Israt", "Munni"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g1_q9",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "D&E&C Vigorous Curettage -> Asherman's",
                    question = "Steps, prerequisite, anaesthetic complications? Vigorous curettage korle ki hobe?",
                    answer = "Asherman's syndrome (uterine synechia) -> amenorrhoea/hypomenorrhoea -> Tx: Hysteroscopic adhesiolysis + Cu-T/Foley + high-dose Estrogen/OCP.",
                    batchTag = "29th",
                    examiners = listOf("Arju", "Israt"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g1_q10",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Cervical Incompetence & Cerclage",
                    question = "How to diagnose? Which instrument used? Suture কখন দেয়, কেন দেয়? Ki ki sutures deya hoy? Amader medical e kon suture deya hoy?",
                    answer = "Passage of No. 6-8 Hegar dilator easily without pain/resistance (non-pregnant), USG internal os >2.5 cm / funneling. Suture at 14 wks (elective). Types: McDonald's (used in DJMCH), Shirodkar, Wurm.",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "Arju")
                ),
                VivaQuestion(
                    id = "g1_q11",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Septic Abortion Grades & Laparotomy",
                    question = "Grading system ase kina? Grade 3 konta ke bole, mx? Kun kun khetre laparotomy korbo?",
                    answer = "Gr I (uterus), Gr II (pelvic adnexa/peritoneum), Gr III (generalized peritonitis/endotoxic shock/AKI/jaundice). Laparotomy: Uterine perforation, bowel injury, gangrenous uterus, unresponsive pelvic abscess/peritonitis.",
                    batchTag = "29th-Munni/Israt",
                    examiners = listOf("Munni", "Israt"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g1_q12",
                    topicId = "g1_abortion",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Septic Abortion Clinical Traps",
                    question = "1) Antibiotic deyar age ki korba? 2) X-ray right dome of diaphragm er niche crescentic gas shadow? 3) Spurious diarrhoea develop korle DX? 4) Uterus gangrenous + baccha nai?",
                    answer = "1) High vaginal swab for C/S + Blood C/S. 2) Uterine perforation (Grade III) -> Laparotomy. 3) Pelvic abscess (in Pouch of Douglas) -> Colpotomy drainage. 4) Hysterectomy + ART / Surrogacy (jehetu uterus nai).",
                    batchTag = "29th/30th-Traps",
                    examiners = listOf("Israt", "Munni"),
                    isOob = true
                )
            )
        ),
        StudyTopic(
            id = "g2_ectopic",
            number = 2,
            discipline = Discipline.GYNAECOLOGY,
            title = "Ectopic Pregnancy",
            subtitle = "Ruptured vs Unruptured, MTX Cutoffs, Cu-T/POP & Scar Ectopic",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("g2_gr10", "GR10", "Ectopic", "Tx options"),
                BoxCard("g2_gr27", "GR27", "Ectopic", "Causes, ruptured presentation"),
                BoxCard("g2_gr31", "GR31", "Ectopic", "High-risk factors, sites, definitive tx"),
                BoxCard("g2_gr38", "GR38", "Ectopic", "Sites, conservative mx"),
                BoxCard("g2_gr46", "GR46", "Ectopic", "Sites, conservative mx"),
                BoxCard("g2_gr48", "GR48", "Ectopic", "Fate of tubal pregnancy"),
                BoxCard("g2_g1", "G(1)", "Ectopic", "Prepare for laparotomy"),
                BoxCard("g2_g27", "G(27)", "Ectopic", "LAP + positive UPT: D/D & mx")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g2_q1",
                    topicId = "g2_ectopic",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Preparing for Emergency Laparotomy",
                    question = "How will you prepare a woman for laparotomy? Ruptured chilo so conservative mx er kono value ase? Unruptured hole ki surgical procedure? Baccha ar chachhe na hole ki korba?",
                    answer = "Prep: 2 wide-bore IV cannulas, blood grouping & cross-matching (arrange 2-3 units blood), catheterize, consent, NPO, shift to OT. Ruptured: NO conservative value (Emergency Laparotomy/Salpingectomy). Unruptured: Linear Salpingostomy / Salpingotomy / Milking. Completed family: Salpingectomy + Contralateral Tubal Ligation (Ma'am tubal ligation bolle khushi hoy!).",
                    batchTag = "29th-Ishrat/Daisy",
                    examiners = listOf("Israt", "Daisy")
                ),
                VivaQuestion(
                    id = "g2_q2",
                    topicId = "g2_ectopic",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Contraception Causing Ectopic",
                    question = "Kon contraceptive use korle emon hote pare? How Cu-T causes ectopic?",
                    answer = "Cu-T (prevents intrauterine implantation, NOT tubal) & POP (slows tubal cilia motility).",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "Arju")
                ),
                VivaQuestion(
                    id = "g2_q3",
                    topicId = "g2_ectopic",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Medical Mx with Methotrexate",
                    question = "Conservative mx kokhon dibo? Indications & drug? Methotrexate kivabe dei?",
                    answer = "MTX 50 mg/m2 or 1 mg/kg IM single/multi-dose. Criteria: Hemodynamically stable, unruptured, size <3.5-4 cm, beta-hCG <3000-5000 IU/L, NO cardiac activity, normal CBC/LFT/RFT.",
                    batchTag = "29th/30th",
                    examiners = listOf("Israt", "Munni")
                ),
                VivaQuestion(
                    id = "g2_q4",
                    topicId = "g2_ectopic",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Scar Ectopic & Expectant Cutoffs",
                    question = "Expectant mx criteria & monitoring? Intrauterine site / Scar ectopic mx?",
                    answer = "Expectant criteria: beta-hCG <1000 IU/L (not 1500), asymptomatic, falling >50%. Monitor serial beta-hCG (>50% drop = favourable). Scar ectopic: Previous C/S scar implantation; Mx: Systemic/local MTX (or KCl into sac), hysteroscopic/laparoscopic excision, UAE (avoid blind D&C!).",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "External"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g2_q5",
                    topicId = "g2_ectopic",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Molar vs Ectopic Differentiation",
                    question = "Kivabe clinically alada korbo? Kontar mx e blood besi lage?",
                    answer = "Molar: large-for-dates uterus, grape-like vesicles, very high beta-hCG, snowstorm USG. Ectopic: acute LAP, empty uterus, adnexal mass. Blood besi lage: Ruptured ectopic (acute massive hemoperitoneum).",
                    batchTag = "29th-Arju/External",
                    examiners = listOf("Arju", "External"),
                    isOob = true
                )
            )
        ),
        StudyTopic(
            id = "g3_gtd",
            number = 3,
            discipline = Discipline.GYNAECOLOGY,
            title = "Gestational Trophoblastic Disease (Molar & Choriocarcinoma)",
            subtitle = "Snowstorm USG, Follow-up Protocol, Lung Mets & Chemo Cutoffs",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("g3_gr15", "GR15", "Molar", "C/F, complications, mx"),
                BoxCard("g3_gr54", "GR54", "Molar", "C/F, complications, mx"),
                BoxCard("g3_gr64", "GR64", "Molar", "C/F, complications, mx"),
                BoxCard("g3_gr28", "GR28", "GTD", "Types, ix, post-tx measures"),
                BoxCard("g3_gr34", "GR34", "GTD", "Types, ix, post-tx measures"),
                BoxCard("g3_gr51", "GR51", "GTT", "GTT types, choriocarcinoma tx"),
                BoxCard("g3_g1", "G(1)", "Molar", "Uterine proliferation during D&C"),
                BoxCard("g3_g39", "G(39)", "Choriocarcinoma", "Cough + haemoptysis 2m post-molar"),
                BoxCard("g3_g53", "G(53)", "Molar", "8 wks amenorrhoea + grape-like mass")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g3_q1",
                    topicId = "g3_gtd",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Molar Diagnosis & Follow-Up Protocol",
                    question = "USG te ki pabe? Ar ki kori? Suction & evacuation korar pore follow up protocol ki?",
                    answer = "USG: Multiple grape-like / Snowstorm appearance. Serum beta-hCG: very high. Follow-up: Serial beta-hCG weekly until 3 normal values, then monthly for 6-12 months + barrier contraception / OCP (once hCG normal; NO IUCD!).",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "Israt")
                ),
                VivaQuestion(
                    id = "g3_q2",
                    topicId = "g3_gtd",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Follow-up Failure & Lung Metastasis",
                    question = "Dhoro follow up dila na, ki hote pare? Cough nie ashle ki dx / Lung metastases hole ki bole?",
                    answer = "Persistent GTD / Invasive mole / Choriocarcinoma (lung metastasis = cannon-ball shadows on CXR).",
                    batchTag = "29th/30th",
                    examiners = listOf("Arju", "Israt")
                ),
                VivaQuestion(
                    id = "g3_q3",
                    topicId = "g3_gtd",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Choriocarcinoma Chemo Traps & Blood Cutoffs",
                    question = "High risk or low risk (lung met)? Treatment? Methotrexate dear age investigation? Chemotherapy dear jnne Hb, WBC koto thaka lagbe?",
                    answer = "Lung met alone with low FIGO score (<=6) = Low risk -> Single-agent Methotrexate (or Actinomycin-D). High risk (>=7 or brain/liver mets) -> EMA-CO. Pre-chemo Ix: CBC, LFT, RFT, CXR, USG. Cutoffs: Hb >=10 g/dL, WBC >=3000-4000/mm3, Platelets >=100,000/mm3.",
                    batchTag = "29th-Munni/Israt",
                    examiners = listOf("Munni", "Israt"),
                    isOob = true
                )
            )
        ),
        StudyTopic(
            id = "g4_fibroid",
            number = 4,
            discipline = Discipline.GYNAECOLOGY,
            title = "Fibroid Uterus, Adenomyosis & Menorrhagia",
            subtitle = "Degenerations, Myomectomy Traps, Vasopressin & Hormone Replacement",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("g4_gr3", "GR3", "Fibroid", "Types & clinical presentation"),
                BoxCard("g4_gr4", "GR4", "Fibroid", "Investigations & management"),
                BoxCard("g4_gr7", "GR7", "Fibroid", "Complications & degenerations"),
                BoxCard("g4_gr30", "GR30", "Fibroid", "Myomectomy details"),
                BoxCard("g4_gr35", "GR35", "Fibroid", "Differential diagnosis"),
                BoxCard("g4_gr36", "GR36", "Fibroid", "Surgical options"),
                BoxCard("g4_gr43", "GR43", "Fibroid", "Medical management"),
                BoxCard("g4_gr47", "GR47", "Fibroid", "Infertility relation"),
                BoxCard("g4_g2", "G(2)", "Fibroid", "Pelvic lump presentation"),
                BoxCard("g4_g13", "G(13)", "Fibroid", "Menorrhagia + lump"),
                BoxCard("g4_g43", "G(43)", "Fibroid", "Myomectomy prerequisites"),
                BoxCard("g4_g57", "G(57)", "Fibroid", "Hysterectomy vs myomectomy"),
                BoxCard("g4_g56", "G(56)", "Fibroid", "Fibroid in pregnancy"),
                BoxCard("g4_gr58b", "GR58(b)", "Adenomyosis", "C/F & management"),
                BoxCard("g4_g8", "G(8)", "Menorrhagia", "Workup & causes"),
                BoxCard("g4_g15a", "G(15)(a)", "Adenomyosis", "Tender boggy uterus"),
                BoxCard("g4_g45", "G(45)", "Adenomyosis", "Menorrhagia + intermenstrual dysmenorrhoea")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g4_q1",
                    topicId = "g4_fibroid",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Types, Menorrhagia & Pain/Degeneration",
                    question = "Kon fibroid e menorrhagia hoy? Kon degeneration e pain beshi hoy? Pregnant lady red degeneration niye asle mx? Fibroid e kokhn pain hbe? Fibroid vascular naki avascular?",
                    answer = "Menorrhagia: Submucosal > Intramural. Painful degeneration: Red degeneration (carneous degeneration). Pregnant red degeneration mx: Conservative! Bed rest, analgesics, hydration (NO surgery during pregnancy). Pain causes: Red degeneration, torsion of pedunculated subserous fibroid, infection, expulsion of polyp, Leiomyosarcoma (sarcomatous change — must say!). Vascularity: Pseudocapsule is vascular; core is relatively avascular (prone to central degeneration).",
                    batchTag = "29th-Arju/Israt/Munni",
                    examiners = listOf("Arju", "Israt", "Munni")
                ),
                VivaQuestion(
                    id = "g4_q2",
                    topicId = "g4_fibroid",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Myomectomy Bleeding Prevention & Alternatives",
                    question = "Bleeding prevent r jonno ki deya hoy? Myomectomy chara ar ki kora jay?",
                    answer = "Bleeding prevention: Intramyometrial Vasopressin (or tourniquet). Alternatives: Uterine Artery Embolization (UAE), HIFU, Hysterectomy.",
                    batchTag = "29th-Arju/Ishrat/Munni",
                    examiners = listOf("Arju", "Israt", "Munni"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g4_q3",
                    topicId = "g4_fibroid",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Post-Myomectomy Delivery & Azoospermia",
                    question = "Mode of delivery post-myomectomy? NVD korle ki hote pare? Male partner azoospermic hole fertility mx?",
                    answer = "Elective C/S if uterine cavity was opened; NVD risks scar rupture. Azoospermia mx: Donor insemination / ICSI (if obstructive).",
                    batchTag = "29th/30th-Ishrat/Munni",
                    examiners = listOf("Israt", "Munni"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g4_q4",
                    topicId = "g4_fibroid",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Drugs Reducing Fibroid Size vs OCP",
                    question = "Which drugs reduce fibroid size? Benefits of OCP in fibroid?",
                    answer = "Shrink size: GnRH analogues, Ulipristal acetate, Mifepristone. OCP: Reduces menorrhagia, does NOT shrink fibroid.",
                    batchTag = "30th-Ishrat/Munni",
                    examiners = listOf("Israt", "Munni"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g4_q5",
                    topicId = "g4_fibroid",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Differentials, Groove Sign & Adenomyosis HRT",
                    question = "Fibroid vs Ovarian tumour? What is dyschezia? Adenomyosis PV findings & surgery? Duita ovary ketey dile recovery korar jonno ki dibo?",
                    answer = "Groove sign present in ovarian tumour (fibroid moves with cervix). Dyschezia = painful defecation. Adenomyosis PV: uniformly enlarged, tender, boggy uterus. Surgery: TAH with BSO. Post-TAH+BSO hormone: Estrogen-only HRT (since uterus removed).",
                    batchTag = "29th/30th",
                    examiners = listOf("Arju", "Munni")
                )
            )
        ),
        StudyTopic(
            id = "g5_ovarian",
            number = 5,
            discipline = Discipline.GYNAECOLOGY,
            title = "Ovarian Tumours & Pelvic Mass",
            subtitle = "Untreated Complications, Fertility-Sparing Dysgerminoma & Staging",
            priority = Priority.HIGH_YIELD,
            boxCards = listOf(
                BoxCard("g5_gr2", "GR2", "Ovarian", "Benign types, untreated complications"),
                BoxCard("g5_gr33c", "GR33(c)", "Ovarian", "Classify, hormone-producing"),
                BoxCard("g5_gr52", "GR52", "Ovarian", "Ovarian enlargement causes, benign vs malignant"),
                BoxCard("g5_g4", "G(4)", "Ovarian", "Pelvic mass evaluation"),
                BoxCard("g5_g21", "G(21)", "Ovarian", "Cystic ovarian mass"),
                BoxCard("g5_g29", "G(29)", "Ovarian", "Torsion presentation"),
                BoxCard("g5_g30", "G(30)", "Ovarian", "Mass + ascites"),
                BoxCard("g5_g37b", "G(37)(b)", "Ovarian", "Tumour markers"),
                BoxCard("g5_g40", "G(40)", "Ovarian", "Malignant workup"),
                BoxCard("g5_g46", "G(46)", "Ovarian", "Benign vs malignant"),
                BoxCard("g5_g51", "G(51)", "Dysgerminoma", "15-yr-old solid lump -> Dysgerminoma")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g5_q1",
                    topicId = "g5_ovarian",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Complications & Age-Based Mx",
                    question = "Complications if untreated? 45-47 yr benign tumour hole ki korba? Malignant hole? Unmarried woman er Dysgerminoma?",
                    answer = "Complications: Torsion (acute pain), squeezing/ischemia, necrosis, rupture, infection, haemorrhage, pseudomyxoma peritonei, malignant change. 45-47 yr benign: TAH + BSO. Malignant: Staging laparotomy / Cytoreductive surgery + chemo. Unmarried Dysgerminoma: Unilateral salpingo-oophorectomy (preserve uterus & normal ovary) + BEP chemo if needed.",
                    batchTag = "29th/30th-Munni/Nipa",
                    examiners = listOf("Munni", "Nipa")
                ),
                VivaQuestion(
                    id = "g5_q2",
                    topicId = "g5_ovarian",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Advanced Malignancy Ix & Histopathology",
                    question = "Advanced malignancy dx korba ekta most common inv? Kon histopathology beshi dangerous?",
                    answer = "Most common inv: CT scan (abdomen & pelvis). Most dangerous histopathology: High-grade Serous / Undifferentiated / Clear cell carcinoma.",
                    batchTag = "29th/30th-Israt/Nipa",
                    examiners = listOf("Israt", "Nipa"),
                    isOob = true
                )
            )
        ),
        StudyTopic(
            id = "g6_infertility",
            number = 6,
            discipline = Discipline.GYNAECOLOGY,
            title = "Infertility, Ovulation & Semen Analysis",
            subtitle = "Fimbria Ovarica, Day 21 Progesterone, AMH, Chromopertubation & Rubin",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("g6_gr1", "GR1", "Infertility", "Female causes & ix protocol"),
                BoxCard("g6_gr2", "GR2", "Infertility", "Male factors"),
                BoxCard("g6_gr52", "GR52", "Infertility", "Endocrine workup"),
                BoxCard("g6_gr6", "GR6", "Ovulation", "Signs & confirmation"),
                BoxCard("g6_gr13c", "GR13(c)", "Ovulation", "Anovulation causes"),
                BoxCard("g6_gr18", "GR18", "Ovulation", "Anovular menstruation"),
                BoxCard("g6_gr37", "GR37", "Ovulation", "Ovulation-inducing drugs"),
                BoxCard("g6_gr41", "GR41", "Infertility", "Clomiphene & Letrozole"),
                BoxCard("g6_gr63", "GR63", "Infertility", "Tubal patency tests"),
                BoxCard("g6_g3", "G(3)", "Infertility", "Primary infertility workup"),
                BoxCard("g6_g14", "G(14)", "Infertility", "PCOS + infertility"),
                BoxCard("g6_g23", "G(23)", "Infertility", "Endometriosis + infertility"),
                BoxCard("g6_g43", "G(43)", "Infertility", "Fibroid + infertility"),
                BoxCard("g6_g54", "G(54)", "Infertility", "Tubal factor"),
                BoxCard("g6_g55", "G(55)", "Infertility", "Secondary infertility 5 yrs post-MR")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g6_q1",
                    topicId = "g6_infertility",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Semen Analysis Cutoffs",
                    question = "WHO criteria chart, Azoospermia vs Oligospermia cutoff, Oligospermia pt k kivabe counselling & Rx?",
                    answer = "Oligospermia: <15-16 million/ml (WHO normal >=15-16M/ml, motility >=40%, normal morphology >=4%). Counselling: avoid heat/smoking/alcohol, treat varicocele/infection, lifestyle, antioxidants; if severe -> IUI / IVF-ICSI.",
                    batchTag = "29th-Munni/Arju",
                    examiners = listOf("Munni", "Arju"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g6_q2",
                    topicId = "g6_infertility",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Ovulation Deep-Dive (Munni Mam Favorite)",
                    question = "Boro fimbria tar nam ki? Oocyte er size koto? Ovulation hoyeche kivabe bujhba? Ovarian reserve hormone? Ovulation pain er nam ki?",
                    answer = "Largest fimbria: Fimbria ovarica. Oocyte size: ~120-140 um. Ovulation proof: BBT (3 cycles, biphasic), Day 21 Progesterone (>10 ng/ml), Cervical mucus (Fern pattern disappears, Spinnbarkeit >10 cm), Endometrial biopsy (Secretory phase), Vaginal smear, USG follicular study, Laparoscopy (corpus luteum/stigma). Reserve hormone: AMH (Anti-Mullerian Hormone). Ovulation pain: Mittelschmerz syndrome.",
                    batchTag = "29th-Munni",
                    examiners = listOf("Munni")
                ),
                VivaQuestion(
                    id = "g6_q3",
                    topicId = "g6_infertility",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Tubal Patency & Block Management",
                    question = "Laparoscopically konta diye test kore? Rubin test keno kore, ki diye kore? Tube 2 tai block hyle mx? 1 ta block hyle conceive hbe?",
                    answer = "Laparoscopic chromopertubation (methylene blue). Rubin test: tubal patency using CO2 gas. Both blocked -> ART / IVF. 1 blocked -> Yes, can conceive via patent tube.",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "Israt")
                )
            )
        ),
        StudyTopic(
            id = "g7_pcos_menopause",
            number = 7,
            discipline = Discipline.GYNAECOLOGY,
            title = "PCOS, Amenorrhoea, Cryptomenorrhoea & Menopause",
            subtitle = "Baldness Clue, New PCOS Name, Imperforate Hymen & Post-Menopausal HRT",
            priority = Priority.HIGH_YIELD,
            boxCards = listOf(
                BoxCard("g7_gr13", "GR13", "Amenorrhoea", "Causes & classification"),
                BoxCard("g7_gr23", "GR23", "Secondary Amenorrhoea", "Post-pill, Asherman's"),
                BoxCard("g7_gr24", "GR24", "Puberty", "Delayed puberty & workup"),
                BoxCard("g7_gr25", "GR25", "Metrorrhagia", "Causes & mx"),
                BoxCard("g7_gr37", "GR37", "PCOS", "Ovulation induction"),
                BoxCard("g7_gr48", "GR48", "Menopause", "Symptoms & HRT"),
                BoxCard("g7_g7", "G(7)", "PCOS", "Rotterdam criteria"),
                BoxCard("g7_g14", "G(14)", "PCOS", "PCOS + infertility"),
                BoxCard("g7_g10", "G(10)", "Primary Amenorrhoea", "Workup"),
                BoxCard("g7_g20", "G(20)", "Primary Amenorrhoea", "Turner / Mullerian agenesis"),
                BoxCard("g7_g36", "G(36)", "Primary Amenorrhoea", "Hormonal causes"),
                BoxCard("g7_g49b", "G(49)(b)", "Primary Amenorrhoea", "Chromosomal workup"),
                BoxCard("g7_g16", "G(16)", "Sheehan's", "Postpartum pituitary necrosis"),
                BoxCard("g7_g44", "G(44)", "Cryptomenorrhoea", "Haematocolpos presentation"),
                BoxCard("g7_g48", "G(48)", "Menopause", "Post-menopausal symptoms")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g7_q1",
                    topicId = "g7_pcos_menopause",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "PCOS Androgenic Clue, Hormones & LOD",
                    question = "Androgenic feature ki? Hormone koto day te? Weight reduction drug? Ovulation induction failure hole ki korba? PCOS er new name ki?",
                    answer = "Androgenic feature: Baldness (Nipa Mam sunte chai!), hirsutism, acne. Hormones: Day 2-3 FSH, LH, TSH, Prolactin; Day 21 Progesterone. Weight drug: Metformin. Induction failure: Laparoscopic ovarian drilling (LOD) / Gonadotropins. New name: Polyendocrine metabolic ovarian syndrome / Poly endocrine metastatic ovarian disease.",
                    batchTag = "30th-Israt/Nipa",
                    examiners = listOf("Israt", "Nipa"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g7_q2",
                    topicId = "g7_pcos_menopause",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Cryptomenorrhoea & Cervical Atresia",
                    question = "Sign, symptoms, ix, tx? Cervical atresia thakle ki korba?",
                    answer = "Tx: Cruciate incision on imperforate hymen. Cervical atresia: Canalization / Reconstruction (or hysterectomy if non-functional).",
                    batchTag = "30th-Arju/Ext",
                    examiners = listOf("Arju", "External"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g7_q3",
                    topicId = "g7_pcos_menopause",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Menopause & Post-Menopausal HRT",
                    question = "Menstruation kotodin bondho thakle menopause? Hysterectomy thakle kon hormone, na kora thakle kon hormone? Dyspareunia & hot flush tx?",
                    answer = "Menopause: 12 months amenorrhoea. Post-hysterectomy: Estrogen only. Intact uterus: Estrogen + Progesterone (progesterone prevents endometrial Ca). Dyspareunia: Local estrogen cream (increases vascularity & mucus). Hot flush: SSRIs/SNRIs, Gabapentin, HRT.",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "Arju")
                )
            )
        ),
        StudyTopic(
            id = "g8_endometriosis",
            number = 8,
            discipline = Discipline.GYNAECOLOGY,
            title = "Endometriosis & Dysmenorrhoea",
            subtitle = "Exact Drug Durations & Chocolate Cyst Laparoscopic Cystectomy",
            priority = Priority.HIGH_YIELD,
            boxCards = listOf(
                BoxCard("g8_gr59", "GR59", "Endometriosis", "Sites of endometriosis"),
                BoxCard("g8_gr11", "GR11", "Dysmenorrhoea", "Primary vs secondary"),
                BoxCard("g8_gr53", "GR53", "Dysmenorrhoea", "Management protocol"),
                BoxCard("g8_g23", "G(23)", "Endometriosis", "Infertility + dysmenorrhoea"),
                BoxCard("g8_g26", "G(26)", "Dysmenorrhoea", "13-yr-old spasmodic dysmenorrhoea"),
                BoxCard("g8_g45", "G(45)", "Endometriosis", "Pelvic pain + nodules"),
                BoxCard("g8_g54", "G(54)", "Endometriosis", "Chocolate cyst")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g8_q1",
                    topicId = "g8_endometriosis",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Endometriosis Drug Names & Exact Durations",
                    question = "Endometriosis + Infertility: Drug name + kotodin dibo? Chocolate cyst mx?",
                    answer = "Ishrat Mam checks exact durations! COCs continuously 6-12 months; Dienogest 2 mg daily 6-12 months; Danazol/GnRH agonists max 6 months. Chocolate cyst mx: Laparoscopic cystectomy.",
                    batchTag = "29th/30th-Israt",
                    examiners = listOf("Israt")
                )
            )
        ),
        StudyTopic(
            id = "g9_contraception",
            number = 9,
            discipline = Discipline.GYNAECOLOGY,
            title = "Contraception (OCP, POP, EC, IUCD, Implant, Barrier)",
            subtitle = "EE Dosing, Safe Period Math, Lippes Loop, Missing Cu-T & Norix/Yuzpe",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("g9_gr8", "GR8", "IUCD", "Mechanism & contraindications"),
                BoxCard("g9_gr17", "GR17", "IUCD", "Insertion timing & complications"),
                BoxCard("g9_gr20", "GR20", "IUCD", "Missing thread workup"),
                BoxCard("g9_gr39", "GR39", "IUCD", "Cu-T vs Mirena"),
                BoxCard("g9_gr55", "GR55", "IUCD", "PPIUCD guidelines"),
                BoxCard("g9_gr62", "GR62", "IUCD", "Perforation & removal"),
                BoxCard("g9_gr65", "GR65", "IUCD", "Non-contraceptive uses"),
                BoxCard("g9_g6a", "G(6)(a)", "IUCD", "Missing thread"),
                BoxCard("g9_g42a", "G(42)(a)", "IUCD", "Displaced IUCD"),
                BoxCard("g9_gr29", "GR29", "OCP", "Composition & generations"),
                BoxCard("g9_gr32", "GR32", "OCP", "Benefits & risks"),
                BoxCard("g9_gr37", "GR37", "Hormonal", "Injectable DMPA / NET-EN"),
                BoxCard("g9_gr42", "GR42", "POP", "Lactation & indications"),
                BoxCard("g9_gr44", "GR44", "EC", "Emergency contraception"),
                BoxCard("g9_gr60", "GR60", "Implant", "Implanon / Jadelle"),
                BoxCard("g9_gr61", "GR61", "Barrier", "Condoms & spermicides"),
                BoxCard("g9_g11", "G(11)", "OCP", "Missed pill rules"),
                BoxCard("g9_g33", "G(33)", "EC", "EC 18 hrs post-coitus"),
                BoxCard("g9_g37a", "G(37)(a)", "Hormonal", "Contraception counseling"),
                BoxCard("g9_g49a", "G(49)(a)", "Contraception", "Post-abortion contraception"),
                BoxCard("g9_g52", "G(52)", "Contraception", "Selection criteria")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g9_q1",
                    topicId = "g9_contraception",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "OCP Doses, Generations & BD Brands",
                    question = "Content, high/low/ultra-low dose, 4th gen OCP, ak patai koyta tab, BD govt tab? Breakthrough vs Withdrawal bleeding? OCP kon CA kore & how it prevents PID?",
                    answer = "EE + Progestin. High = 50 mcg EE, Low = 30-35 mcg EE, Ultra-low = 15-20 mcg EE (depends on oestrogen dose!). 4th gen: Drospirenone, Dienogest (progestin changed). Pack: 28 (21 active + 7 iron). BD govt tab: Shukhi (earlier Maya). Active tab bleeding = Breakthrough bleeding; Iron tab bleeding = Withdrawal bleeding. Cancers: Ca cervix, Ca breast slightly; protects against Ovarian & Endometrial Ca. PID prevention: Thick cervical mucus blocks ascending bacteria.",
                    batchTag = "29th/30th-Munni",
                    examiners = listOf("Munni"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g9_q2",
                    topicId = "g9_contraception",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Risk Period Math & Emergency Contraception",
                    question = "Risk period in 28d cycle? 14th vs 22nd day coitus pregnancy chance? Safe period in 35d cycle? BD market EC names, Yuzpe, Mifepristone & device?",
                    answer = "28d risk period: Day 10-17. Day 14 vs 22: Higher chance on Day 14 (ovulation). 35d cycle: ovulation ~Day 21 -> fertile ~Day 14-24. BD brands: Norix, Emcon, Postinor (LNG 1.5 mg). OCP as EC (Yuzpe): 4+4 pills 12 hrs apart. Mifepristone: 10-25 mg. Device: Cu-T within 5 days.",
                    batchTag = "29th-Arju/Ext",
                    examiners = listOf("Arju", "External"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "g9_q3",
                    topicId = "g9_contraception",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Lippes Loop, Lifespans & Missing Cu-T",
                    question = "Non-hormonal non-copper IUCD? Cu-T/Mirena/Implant/DMPA lifespan? Implant vs DMPA better? IUCD non-contraceptive use? Missing Cu-T mx?",
                    answer = "Non-hormonal non-copper IUCD: Lippes loop. Lifespans: Cu-T 380A = 10 yrs, Mirena = 5 yrs, Implanon = 3 yrs, Jadelle = 5 yrs, DMPA = 150 mg IM q3m, NET-EN = 200 mg IM q2m. Better: Implant over DMPA. Non-contraceptive use: Asherman's syndrome (post-adhesiolysis). Missing Cu-T mx: Clinical speculum exam -> USG / X-ray abdomen & pelvis with uterine sound -> Hysteroscopic removal (if intrauterine) or Laparoscopy/Laparotomy (if abdominal).",
                    batchTag = "29th-Ishrat/Munni",
                    examiners = listOf("Israt", "Munni"),
                    isOob = true
                )
            )
        ),
        StudyTopic(
            id = "g10_prolapse_pid_ca",
            number = 10,
            discipline = Discipline.GYNAECOLOGY,
            title = "Prolapse, PID, Vaginal Infections, Ca Cervix & Fistula",
            subtitle = "Decubitus Ulcer, Candida vs Trichomonas, VIA Pink/Blue & Urinary Retention",
            priority = Priority.HIGH_YIELD,
            boxCards = listOf(
                BoxCard("g10_gr33a", "GR33(a)", "Prolapse", "Fothergill's operation"),
                BoxCard("g10_gr58a", "GR58(a)", "Prolapse", "Staging & supports"),
                BoxCard("g10_gr59", "GR59", "Prolapse", "Cystocele & rectocele"),
                BoxCard("g10_g9b", "G(9)(b)", "Prolapse", "2nd vs 3rd degree"),
                BoxCard("g10_g15b", "G(15)(b)", "Prolapse", "Decubitus ulcer"),
                BoxCard("g10_g17", "G(17)", "Prolapse", "Ward Mayo's VH+PFR"),
                BoxCard("g10_g22", "G(22)", "Prolapse", "Vault prolapse"),
                BoxCard("g10_g25", "G(25)", "Prolapse", "Nulliparous prolapse"),
                BoxCard("g10_g31", "G(31)", "Prolapse", "Conservative ring pessary"),
                BoxCard("g10_gr20", "GR20", "PID", "Diagnostic criteria & Rx"),
                BoxCard("g10_gr26", "GR26", "Infections", "60-yr widow offensive discharge -> Senile vaginitis / Exclude Ca"),
                BoxCard("g10_g18", "G(18)", "PID", "Chronic pelvic pain"),
                BoxCard("g10_g32", "G(32)", "Infections", "Bacterial vaginosis / TV"),
                BoxCard("g10_g38b", "G(38)(b)", "Infections", "Vaginal discharge D/D"),
                BoxCard("g10_g47", "G(47)", "Candidiasis", "7 yrs OCP + 14d antibiotics -> Candidiasis"),
                BoxCard("g10_gr33b", "GR33(b)", "Ca Cervix", "FIGO staging & screening"),
                BoxCard("g10_gr58c", "GR58(c)", "Ca Endometrium", "Postmenopausal bleeding"),
                BoxCard("g10_g12", "G(12)", "Ca Cervix", "Risk factors & HPV"),
                BoxCard("g10_g34", "G(34)", "Screening", "VIA pink vs blue card"),
                BoxCard("g10_g35", "G(35)", "Ca Cervix", "Wertheim's hysterectomy"),
                BoxCard("g10_g41", "G(41)", "Ca Cervix", "Contact bleeding"),
                BoxCard("g10_g28", "G(28)", "Ca Endometrium", "Endometrial hyperplasia"),
                BoxCard("g10_gr52", "GR52", "Fistula", "VVF causes & repair"),
                BoxCard("g10_g38a", "G(38)(a)", "VVF", "Continuous dribbling post-labour"),
                BoxCard("g10_g42b", "G(42)(b)", "VVF", "Three-swab test"),
                BoxCard("g10_g6b", "G(6)(b)", "Urinary", "Retention in pregnancy")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "g10_q1",
                    topicId = "g10_prolapse_pid_ca",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Prolapse Congenital Cause & Decubitus Ulcer",
                    question = "Prolapse congenital cause? Decubitus ulcer mechanism?",
                    answer = "Congenital cause: Pelvic floor weakness. Decubitus ulcer: Venous congestion + friction + trauma to dependent part.",
                    batchTag = "29th/30th",
                    examiners = listOf("Arju", "Munni")
                ),
                VivaQuestion(
                    id = "g10_q2",
                    topicId = "g10_prolapse_pid_ca",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Candidiasis vs Trichomoniasis",
                    question = "Antibiotic kivabe candidiasis kore? Trichomoniasis menstruation er sathe relation? Rx?",
                    answer = "Antibiotics kill normal Doderlein lactobacilli -> increased vaginal pH -> Candida overgrowth. Trichomoniasis symptoms worsen during/just after menstruation due to increased vaginal pH. Rx: Fluconazole/Clotrimazole for Candida vs Metronidazole for Trichomonas (treat partner!).",
                    batchTag = "29th-Arju",
                    examiners = listOf("Arju")
                ),
                VivaQuestion(
                    id = "g10_q3",
                    topicId = "g10_prolapse_pid_ca",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Ca Cervix VIA & Postmenopausal Bleeding",
                    question = "VIA test pink vs blue card? Confirmation? Postmenopausal bleeding D/D?",
                    answer = "VIA: Pink = positive/referral; Blue = negative. Confirmation: Biopsy & histopathology. Postmenopausal bleeding D/D: Endometrial Ca, Cervical Ca, Decubitus ulcer if prolapse.",
                    batchTag = "29th",
                    examiners = listOf("Munni", "Israt")
                ),
                VivaQuestion(
                    id = "g10_q4",
                    topicId = "g10_prolapse_pid_ca",
                    discipline = Discipline.GYNAECOLOGY,
                    title = "Urinary Retention in Pregnancy",
                    question = "Mechanism of urinary retention in gravid uterus?",
                    answer = "Retroverted gravid uterus impacted in pelvis at 12-14 wks pushes cervix anteriorly compressing urethra.",
                    batchTag = "30th-Munni",
                    examiners = listOf("Munni")
                )
            )
        )
    )
}
