package com.example.data

object ObsData {

    val topics: List<StudyTopic> = listOf(
        StudyTopic(
            id = "o1_anc",
            number = 1,
            discipline = Discipline.OBSTETRICS,
            title = "ANC, Immunization & Fetal Assessment",
            subtitle = "1st Trimester USG List, 7 Basic Labs & Inverted Pyramid ANC Model",
            priority = Priority.HIGH_YIELD,
            boxCards = listOf(
                BoxCard("o1_or2", "OR2", "ANC", "Objectives & visit schedule"),
                BoxCard("o1_or5", "OR5", "ANC", "High-risk pregnancy screening"),
                BoxCard("o1_or7", "OR7", "ANC", "Immunization (TT/Td)"),
                BoxCard("o1_or20", "OR20", "Fetal Assessment", "Biophysical profile & CTG"),
                BoxCard("o1_or26", "OR26", "ANC", "Nutritional advice & supplements"),
                BoxCard("o1_or32", "OR32", "ANC", "Warning signs in pregnancy"),
                BoxCard("o1_o28", "O(28)", "ANC", "Booking visit investigations"),
                BoxCard("o1_o52", "O(52)", "Fetal Assessment", "DFMC & NST")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "o1_q1",
                    topicId = "o1_anc",
                    discipline = Discipline.OBSTETRICS,
                    title = "1st Trimester USG (Israt Mam Must-Hear List)",
                    question = "1st trimester USG te ki ki dekhe?",
                    answer = "Confirm intrauterine pregnancy, number of sacs/fetuses, cardiac activity (viability), CRL (gestational age), exclude ectopic/molar/adnexal mass.",
                    batchTag = "29th/30th-Israt",
                    examiners = listOf("Israt")
                ),
                VivaQuestion(
                    id = "o1_q2",
                    topicId = "o1_anc",
                    discipline = Discipline.OBSTETRICS,
                    title = "7 Basic ANC Investigations & EDD without LMP",
                    question = "7 basic ANC investigations ki ki? LMP na janle EDD kemne ber korba?",
                    answer = "7 Labs: Hb%, Blood grouping & Rh typing, RBS/OGTT, Urine R/E, HBsAg, VDRL, HIV / USG. EDD without LMP: 1st trimester USG (CRL) / Quickening / SFH.",
                    batchTag = "29th",
                    examiners = listOf("Israt", "Daisy")
                ),
                VivaQuestion(
                    id = "o1_q3",
                    topicId = "o1_anc",
                    discipline = Discipline.OBSTETRICS,
                    title = "High-Risk ANC Schedule",
                    question = "Modern high-risk ANC schedule model er nam ki?",
                    answer = "Inverted Pyramid Model (early 1st-trimester intensive screening to stratify risk).",
                    batchTag = "29th-External",
                    examiners = listOf("External"),
                    isOob = true
                )
            )
        ),
        StudyTopic(
            id = "o2_pet_eclampsia",
            number = 2,
            discipline = Discipline.OBSTETRICS,
            title = "PET, HELLP Syndrome & Eclampsia (MgSO4)",
            subtitle = "Pritchard Regimen, Narrow Therapeutic Index, HELLP & 10 Prognostic Signs",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("o2_or6", "OR6", "Pre-eclampsia", "Definition, pathogenesis, mx"),
                BoxCard("o2_or10", "OR10", "Eclampsia", "Immediate mx & fits control"),
                BoxCard("o2_or12", "OR12", "MgSO4", "Regimen, toxicity & antidote"),
                BoxCard("o2_or16", "OR16", "HELLP", "Criteria & termination"),
                BoxCard("o2_or27", "OR27", "HTN in Pregnancy", "Classification & drugs"),
                BoxCard("o2_or36", "OR36", "Eclampsia", "Complications & prognosis"),
                BoxCard("o2_o6", "O(6)", "Pre-eclampsia", "Severe PE features"),
                BoxCard("o2_o15a", "O(15)(a)", "Eclampsia", "Antepartum eclampsia mx"),
                BoxCard("o2_o20a", "O(20)(a)", "HELLP", "Epigastric pain + jaundice"),
                BoxCard("o2_o21", "O(21)", "Pre-eclampsia", "Antihypertensives"),
                BoxCard("o2_o44", "O(44)", "Eclampsia", "Postpartum eclampsia")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "o2_q1",
                    topicId = "o2_pet_eclampsia",
                    discipline = Discipline.OBSTETRICS,
                    title = "Pathogenesis & End Organ Symptoms",
                    question = "PE pathogenesis, epigastric pain & blurring of vision keno hoy?",
                    answer = "Vasodilators (PGI2, NO) decrease & Vasopressors (TXA2, Endothelin) increase from placenta. Epigastric pain: Glisson's capsule stretch (hepatic edema/haemorrhage). Blurring of vision: Retinal arteriolar spasm / edema.",
                    batchTag = "29th",
                    examiners = listOf("Munni", "Daisy")
                ),
                VivaQuestion(
                    id = "o2_q2",
                    topicId = "o2_pet_eclampsia",
                    discipline = Discipline.OBSTETRICS,
                    title = "PE with BP 100/80 Trap",
                    question = "BP 100/80 thakleo kokhn PE bolbo?",
                    answer = "If baseline BP was very low (e.g. 70/50, rise >=30/15) or atypical PE/HELLP.",
                    batchTag = "29th-Munni",
                    examiners = listOf("Munni"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "o2_q3",
                    topicId = "o2_pet_eclampsia",
                    discipline = Discipline.OBSTETRICS,
                    title = "HELLP Values & Proteinuria Cutoffs",
                    question = "HELLP diagnostic values? Proteinuria vs Massive proteinuria? 4 oral antihypertensives & IV Labetalol dose?",
                    answer = "HELLP: Haemolysis (LDH >600, schistocytes, high bilirubin), Elevated Liver enzymes (AST/ALT >=2x normal / >70), Low Platelets (<100,000/mm3). Proteinuria = >=300 mg/24h (>=1+ dipstick); Massive = >=5 g/24h (>=3+/4+). Oral drugs: Methyldopa (1st line), Labetalol, Nifedipine, Prazosin/Hydralazine. IV Labetalol: 20 mg IV stat -> 40 mg -> 80 mg q10-15 min.",
                    batchTag = "29th-Israt",
                    examiners = listOf("Israt", "Daisy")
                ),
                VivaQuestion(
                    id = "o2_q4",
                    topicId = "o2_pet_eclampsia",
                    discipline = Discipline.OBSTETRICS,
                    title = "MgSO4 Complete Drill & Neuroprotection",
                    question = "PE vs Eclampsia MgSO4 dose? Pritchard regimen? Pre-requisites? Therapeutic index & antidote? 32 wks PE termination e ki dibo?",
                    answer = "In PE: Loading dose only to prevent fits (or as per protocol). In Eclampsia: Loading + Maintenance. Pritchard: 4 g IV (20% = 8 ml of 50% + 12 ml NS/DW slowly over 5-10 min) + 10 g IM (5 g each buttock) = 14 g; Maintenance: 5 g IM q4h. Pre-requisites: Knee jerk present, RR >=16/min (or >=12), Urine output >=30 ml/hr. Therapeutic index: Narrow (therapeutic 4-7 mEq/L; respiratory depression >12). Antidote: 10% Calcium gluconate 10 ml IV slowly. 32 wks termination: Steroid (Dexa 6 mg IM q12h x 4 / Betamethasone) + [OOB] MgSO4 for fetal neuroprotection!",
                    batchTag = "29th-Munni/Ishrat",
                    examiners = listOf("Munni", "Israt"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "o2_q5",
                    topicId = "o2_pet_eclampsia",
                    discipline = Discipline.OBSTETRICS,
                    title = "10 Prognostic Signs of Eclampsia",
                    question = "10 poor prognostic signs of Eclampsia ki ki?",
                    answer = "Long interval between 1st fit & admission, >10 fits, deep coma, Temp >102 F, Pulse >120, BP >200 systolic or shock, oliguria/anuria, jaundice, pulmonary edema, non-response to Rx.",
                    batchTag = "29th-Israt",
                    examiners = listOf("Israt"),
                    isOob = true
                )
            )
        ),
        StudyTopic(
            id = "o3_aph",
            number = 3,
            discipline = Discipline.OBSTETRICS,
            title = "APH (Placenta Praevia & Abruptio Placentae)",
            subtitle = "Type 2 Posterior Danger, Stallworthy's Sign, Couvelaire & ARM in Abruptio",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("o3_or15", "OR15", "Abruptio", "Abruptio, varieties, Couvelaire uterus"),
                BoxCard("o3_o12", "O(12)", "Placenta Praevia", "Types & painless bleeding"),
                BoxCard("o3_o25", "O(25)", "Placenta Praevia", "Macafee & Johnson expectant mx"),
                BoxCard("o3_o31b", "O(31)(b)", "Abruptio", "Concealed vs revealed"),
                BoxCard("o3_o41", "O(41)", "APH", "Painless vs painful APH D/D"),
                BoxCard("o3_o42", "O(42)", "Placenta Praevia", "Mode of delivery"),
                BoxCard("o3_o49", "O(49)", "Abruptio", "DIC & Couvelaire uterus")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "o3_q1",
                    topicId = "o3_aph",
                    discipline = Discipline.OBSTETRICS,
                    title = "Placenta Praevia Traps",
                    question = "Modern ix? Type 2 posterior most dangerous kno? Where NVD possible? APH to PPH keno hoy?",
                    answer = "Modern ix: TVS / USG with Color Doppler (exclude accreta). Type 2 posterior dangerous: Lies between fetal head & sacral promontory -> cord/placenta compression, prevents engagement (Stallworthy's sign), severe bleeding. NVD possible: Type 1 & Type 2 anterior (if bleeding mild & head engaged). APH to PPH: LUS has poor muscle retraction.",
                    batchTag = "29th-Daisy/Munni",
                    examiners = listOf("Daisy", "Munni")
                ),
                VivaQuestion(
                    id = "o3_q2",
                    topicId = "o3_aph",
                    discipline = Discipline.OBSTETRICS,
                    title = "Abruptio Concealed Findings & Why ARM",
                    question = "Concealed per abdominal findings? Why ARM in Abruptio?",
                    answer = "Per abdomen: Tense, tender, woody-hard uterus, SFH > gestational age, absent FHS, fetal parts not felt. Why ARM: Relieves intrauterine tension, decreases bleeding, decreases thromboplastin entry (prevents DIC), initiates labour (even if fetus dead in concealed, ARM helps induce/relieve tension!).",
                    batchTag = "29th",
                    examiners = listOf("Daisy", "Israt")
                )
            )
        ),
        StudyTopic(
            id = "o4_pph_labour",
            number = 4,
            discipline = Discipline.OBSTETRICS,
            title = "PPH, Labour, AMTSL, Placenta Exam & Episiotomy",
            subtitle = "Saiba's Condom, Artery Ligation Collateral, MMR/SDG & AMTSL Trap",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("o4_or5", "OR5", "PPH", "High-risk PPH prediction"),
                BoxCard("o4_or6", "OR6", "PPH", "Atonic vs traumatic PPH"),
                BoxCard("o4_or50", "OR50", "PPH", "Stepwise PPH management"),
                BoxCard("o4_o3", "O(3)", "PPH", "3rd stage haemorrhage"),
                BoxCard("o4_o4", "O(4)", "PPH", "Atonic PPH mx"),
                BoxCard("o4_o7b", "O(7)(b)", "PPH", "Condom tamponade"),
                BoxCard("o4_o13", "O(13)", "PPH", "Cervical tear repair"),
                BoxCard("o4_o17", "O(17)", "PPH", "Surgical hemostasis"),
                BoxCard("o4_o23", "O(23)", "PPH", "Blood transfusion in PPH"),
                BoxCard("o4_o27_2", "O(27)(2)", "PPH", "Retained placenta"),
                BoxCard("o4_o37", "O(37)", "PPH", "Secondary PPH"),
                BoxCard("o4_o38", "O(38)", "PPH", "Shock in PPH"),
                BoxCard("o4_o51", "O(51)", "PPH", "Prevention by AMTSL"),
                BoxCard("o4_or7", "OR7", "Labour", "Normal labour stages"),
                BoxCard("o4_or9", "OR9", "Labour", "Mechanism of labour"),
                BoxCard("o4_or11", "OR11", "Labour", "Partograph"),
                BoxCard("o4_or20", "OR20", "Labour", "Intrapartum monitoring"),
                BoxCard("o4_or21", "OR21", "Labour", "Induction of labour"),
                BoxCard("o4_or30", "OR30", "AMTSL", "Active management 3rd stage"),
                BoxCard("o4_or32", "OR32", "Labour", "Pain relief in labour"),
                BoxCard("o4_or33", "OR33", "Episiotomy", "Indications, timing, repair"),
                BoxCard("o4_or46", "OR46", "Labour", "Trial of scar / VBAC"),
                BoxCard("o4_or13", "OR13", "Placenta", "Placenta examination"),
                BoxCard("o4_or17", "OR17", "Placenta", "Retained placenta"),
                BoxCard("o4_or25", "OR25", "Placenta", "Succenturiata lobe"),
                BoxCard("o4_or40", "OR40", "Placenta", "Placenta accreta spectrum"),
                BoxCard("o4_o8", "O(8)", "Episiotomy", "Mediolateral vs median"),
                BoxCard("o4_o36b", "O(36)(b)", "Placenta", "Manual removal")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "o4_q1",
                    topicId = "o4_pph_labour",
                    discipline = Discipline.OBSTETRICS,
                    title = "PPH Types & Stepwise Atonic Mx",
                    question = "True PPH vs 3rd stage haemorrhage? Atonic PPH mx? Anti-shock garment available? 2ta uterine artery ligate korle uterus valo thakbe & menstruation hobe?",
                    answer = "True PPH (after placenta expulsion) vs 3rd stage haemorrhage (before placenta expulsion). Atonic mx: Uterine massage, Oxytocin, Ergometrine (avoid in HTN/heart disease), Misoprostol, Carboprost, Bimanual compression, Condom tamponade (Saiba's method), Bilateral uterine/utero-ovarian/internal iliac ligation, B-Lynch, Hysterectomy. Anti-shock garment: No in our setting. Bilateral uterine ligation: Yes, uterus survives & menstruation continues via rich collateral circulation.",
                    batchTag = "29th",
                    examiners = listOf("Munni", "Israt"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "o4_q2",
                    topicId = "o4_pph_labour",
                    discipline = Discipline.OBSTETRICS,
                    title = "BD MMR & SDG Target",
                    question = "BD current MMR & SDG target? #1 cause of MMR?",
                    answer = "MMR: 121 (UNICEF 2023) / 73.2 (Health Ministry 2025); SDG target <70 by 2030. 1st cause: Haemorrhage (PPH).",
                    batchTag = "29th",
                    examiners = listOf("External", "Munni"),
                    isOob = true
                ),
                VivaQuestion(
                    id = "o4_q3",
                    topicId = "o4_pph_labour",
                    discipline = Discipline.OBSTETRICS,
                    title = "Traumatic PPH & AMTSL Trap",
                    question = "Cervical tear suture, instrument & position? AMTSL benefit & steps trap?",
                    answer = "Cervical tear: Repair with 0/1 Chromic catgut or Vicryl; hold cervix with Sponge holding forceps in Lithotomy position. AMTSL benefit: reduces PPH by ~60%, reduces 3rd stage duration. TRAP: Do NOT say cord clamp/cut/divide as an AMTSL step!",
                    batchTag = "29th/30th-Arju/Ext",
                    examiners = listOf("Arju", "External", "Israt")
                ),
                VivaQuestion(
                    id = "o4_q4",
                    topicId = "o4_pph_labour",
                    discipline = Discipline.OBSTETRICS,
                    title = "Placenta Exam & Manual Removal",
                    question = "Placenta surfaces & cord vessels? Missing cotyledon / Succenturiata lobe? Retained placenta anaesthesia?",
                    answer = "Maternal surface (rough, 15-20 cotyledons, greyish-red); Fetal surface (smooth, shiny amnion, vessels radiating from cord); Cord (2 arteries, 1 vein). Missing cotyledon -> Explore uterus under GA. Succenturiata lobe -> Accessory lobe; check vessels at membrane margin! Manual removal: Under General Anaesthesia (pain jeno na hoy & relaxation).",
                    batchTag = "29th-Munni",
                    examiners = listOf("Munni")
                )
            )
        ),
        StudyTopic(
            id = "o5_prolonged_iud",
            number = 5,
            discipline = Discipline.OBSTETRICS,
            title = "Prolonged / Obstructed Labour, Fetal Distress & IUD",
            subtitle = "Forceps vs Ventouse, Scalp pH, Destructive Ops & IUD Confirmation",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("o5_or2", "OR2", "Prolonged Labour", "Partograph alert/action lines"),
                BoxCard("o5_or35", "OR35", "Obstructed Labour", "C/F, Bandl's ring, rupture"),
                BoxCard("o5_or46", "OR46", "Operative Delivery", "Forceps vs Ventouse"),
                BoxCard("o5_or52", "OR52", "Obstructed Labour", "Destructive operations"),
                BoxCard("o5_o3", "O(3)", "Obstructed Labour", "Maternal & fetal complications"),
                BoxCard("o5_o5", "O(5)", "Fetal Distress", "Intrapartum management"),
                BoxCard("o5_o14", "O(14)", "Operative", "Vacuum vs forceps indications"),
                BoxCard("o5_o17", "O(17)", "Operative", "C/S indications"),
                BoxCard("o5_o18", "O(18)", "Obstructed", "Vagina dry & hot"),
                BoxCard("o5_o22", "O(22)", "Prolonged", "CPD diagnosis"),
                BoxCard("o5_o26", "O(26)", "Operative", "Forceps prerequisites"),
                BoxCard("o5_o47a", "O(47)(a)", "Obstructed", "Rupture uterus"),
                BoxCard("o5_or1", "OR1", "IUD", "Definition & causes"),
                BoxCard("o5_or3", "OR3", "Fetal Distress", "Causes & CTG changes"),
                BoxCard("o5_or14", "OR14", "IUD", "Radiological signs & mx"),
                BoxCard("o5_or21", "OR21", "IUD", "Induction with Foley/Miso"),
                BoxCard("o5_or37", "OR37", "Fetal Distress", "Fetal acidosis & scalp pH"),
                BoxCard("o5_or48", "OR48", "IUD", "DIC screening in IUD"),
                BoxCard("o5_o16", "O(16)", "IUD", "Expectant vs active mx"),
                BoxCard("o5_o30", "O(30)", "Fetal Distress", "Meconium stained liquor"),
                BoxCard("o5_o35a", "O(35)(a)", "IUD", "Spalding & Robert's sign")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "o5_q1",
                    topicId = "o5_prolonged_iud",
                    discipline = Discipline.OBSTETRICS,
                    title = "Vagina Dry & Hot + Destructive Ops",
                    question = "Vagina dry & hot findings? Hydrocephalus & dead transverse lie destructive ops?",
                    answer = "Vagina dry & hot = Obstructed labour -> Immediate IV fluid, Abx, Catheter, C/S (if live) or Craniotomy (if dead). Hydrocephalus -> Craniotomy. Dead transverse lie -> Decapitation / Evisceration.",
                    batchTag = "29th",
                    examiners = listOf("Arju", "Daisy")
                ),
                VivaQuestion(
                    id = "o5_q2",
                    topicId = "o5_prolonged_iud",
                    discipline = Discipline.OBSTETRICS,
                    title = "Fetal Distress + Forceps vs Ventouse",
                    question = "Can we do Ventouse in fetal distress or caput? Confirmatory ix? Fetal kick? Brady vs Tachycardia? Which acidosis?",
                    answer = "Ventouse in fetal distress: NO! (Takes longer, increases intracranial pressure; use Forceps). Head with Caput: Use Forceps (ventouse slips/worsens caput). Confirmatory ix: Fetal scalp blood pH (<7.20). Fetal kick: <10 in 12 hrs. Brady vs Tachycardia: Tachycardia is better (early compensation) than late bradycardia (severe hypoxia). Acidosis: Metabolic acidosis (lactic).",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "Israt")
                ),
                VivaQuestion(
                    id = "o5_q3",
                    topicId = "o5_prolonged_iud",
                    discipline = Discipline.OBSTETRICS,
                    title = "IUD Confirmation, DIC & Foley Induction",
                    question = "<28 wks cutoff? Confirm IUD? Coagulation profile during expectant mx? Intracervical Foley catheter kokhon?",
                    answer = "<28 wks = Abortion. Confirm: Absent FHS on USG; X-ray: Spalding sign, Robert's sign, hyperflexion. Coagulation profile: Rule out DIC. Intracervical Foley catheter: When cervix unfavourable/unripe for induction.",
                    batchTag = "29th/30th",
                    examiners = listOf("Israt", "Munni")
                )
            )
        ),
        StudyTopic(
            id = "o6_preterm_breech_rh",
            number = 6,
            discipline = Discipline.OBSTETRICS,
            title = "Preterm, PROM, Post-Dated, Breech, Twins & Rh-Negative",
            subtitle = "Pooling Sign, Burns-Marshall, Twin Fingerprints & Anti-D 0.1 ml Rule",
            priority = Priority.MUST_CRACK,
            boxCards = listOf(
                BoxCard("o6_or22", "OR22", "Preterm", "Tocolytics & steroids"),
                BoxCard("o6_or42", "OR42", "PROM", "Diagnosis & chorioamnionitis"),
                BoxCard("o6_or44", "OR44", "Preterm", "Causes & prevention"),
                BoxCard("o6_or47", "OR47", "PROM", "PPROM conservative mx"),
                BoxCard("o6_o19", "O(19)", "PROM", "Pooling & Nitrazine test"),
                BoxCard("o6_o34", "O(34)", "Preterm", "32 wks preterm labour"),
                BoxCard("o6_o45", "O(45)", "PROM", "Term PROM management"),
                BoxCard("o6_o46", "O(46)", "Preterm", "KMC & preterm care"),
                BoxCard("o6_o48", "O(48)", "Preterm", "Nifedipine vs atosiban"),
                BoxCard("o6_or4", "OR4", "Post-dated", "Assessment & induction"),
                BoxCard("o6_or40", "OR40", "Post-maturity", "Placental insufficiency"),
                BoxCard("o6_o1", "O(1)", "Post-dated", "41 wks management"),
                BoxCard("o6_o22", "O(22)", "Post-dated", "Meconium & oligohydramnios"),
                BoxCard("o6_o31a", "O(31)(a)", "Post-dated", "Bishop score"),
                BoxCard("o6_or31", "OR31", "Breech", "Types, ECV & assisted delivery"),
                BoxCard("o6_o15b", "O(15)(b)", "Breech", "Aftercoming head methods"),
                BoxCard("o6_o29", "O(29)", "Transverse Lie", "Neglected shoulder presentation"),
                BoxCard("o6_o47b", "O(47)(b)", "Breech", "C/S indications in breech"),
                BoxCard("o6_o10", "O(10)", "Twins", "Complications of twins"),
                BoxCard("o6_o20b", "O(20)(b)", "Twins", "Delivery of 2nd twin"),
                BoxCard("o6_o27", "O(27)", "Twins", "Monozygotic vs dizygotic"),
                BoxCard("o6_o35b", "O(35)(b)", "Twins", "TTTS & discordant twins"),
                BoxCard("o6_o40b", "O(40)(b)", "Twins", "Locked twins"),
                BoxCard("o6_or19", "OR19", "Rh-Negative", "Isoimmunization & Anti-D"),
                BoxCard("o6_or49", "OR49", "Rh-Negative", "ICT & MCA Doppler"),
                BoxCard("o6_o39", "O(39)", "Rh-Negative", "Postpartum Anti-D protocol"),
                BoxCard("o6_o43", "O(43)", "Rh-Negative", "Hydrops fetalis")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "o6_q1",
                    topicId = "o6_preterm_breech_rh",
                    discipline = Discipline.OBSTETRICS,
                    title = "Preterm Labour & PROM Pooling Sign",
                    question = "Preterm labour true pain & dilation cutoff mx? PROM confirmatory clinical sign?",
                    answer = "True pain (>40s, >3/10 min). <=2-3 cm dilated -> Arrest with bed rest, hydration, tocolytics (Nifedipine, MgSO4; steroids if <34 wks). >=4 cm -> CTG, gentle delivery, liberal episiotomy, forceps. PROM clinical sign: Per-speculum Pooling sign (amniotic fluid pooling in posterior fornix).",
                    batchTag = "29th-Ext/Arju",
                    examiners = listOf("External", "Arju")
                ),
                VivaQuestion(
                    id = "o6_q2",
                    topicId = "o6_preterm_breech_rh",
                    discipline = Discipline.OBSTETRICS,
                    title = "Breech Assisted Delivery & Head Methods",
                    question = "Breech kokhon assist korbo? Aftercoming head methods? High-up vs Low-down head?",
                    answer = "Assist after shoulder delivery (NOT before!). Methods: Burns-Marshall, Mauriceau-Smellie-Veit (Malar flexion + shoulder traction), Piper's forceps. High-up head -> Jaw flexion shoulder traction / Forceps; Low-down -> Burns-Marshall.",
                    batchTag = "29th/30th-Daisy",
                    examiners = listOf("Daisy")
                ),
                VivaQuestion(
                    id = "o6_q3",
                    topicId = "o6_preterm_breech_rh",
                    discipline = Discipline.OBSTETRICS,
                    title = "Twins Traps & Monozygotic Fingerprints",
                    question = "1st baby er por ki deya jabe na? IPV needs which anaesthesia? Monozygotic twins differ in what?",
                    answer = "Never give ergometrine after 1st baby (traps 2nd twin!). Internal podalic version needs GA. Monozygotic twins differ in Fingerprints.",
                    batchTag = "29th/30th-Munni",
                    examiners = listOf("Munni")
                ),
                VivaQuestion(
                    id = "o6_q4",
                    topicId = "o6_preterm_breech_rh",
                    discipline = Discipline.OBSTETRICS,
                    title = "Rh-Negative Sensitization & Anti-D Trap",
                    question = "1st baby affected keno hoy na? Blood needed to sensitize? ABO incompatibility effect? Post-delivery cord blood tests & when NOT to give Anti-D?",
                    answer = "1st baby unaffected (sensitization occurs at 1st delivery). Blood needed: 0.1 ml. ABO incompatibility protects mother (fetal RBCs lysed before Rh sensitization). Post-delivery: Collect cord blood (ABO/Rh, Direct Coombs, Bilirubin, Hb). If baby affected / DCT positive -> Do NOT give Anti-D to mother! Otherwise give Anti-D 300 mcg IM within 72 hrs.",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "Israt")
                )
            )
        ),
        StudyTopic(
            id = "o7_gdm_puerperium",
            number = 7,
            discipline = Discipline.OBSTETRICS,
            title = "GDM, Hyperemesis, Puerperium & Breast Complications",
            subtitle = "Macrosomia Mechanism, Wernicke's, Sepsis Triad & Radial Incision",
            priority = Priority.HIGH_YIELD,
            boxCards = listOf(
                BoxCard("o7_or5", "OR5", "GDM", "Screening & OGTT cutoffs"),
                BoxCard("o7_or39", "OR39", "GDM", "Maternal & fetal complications"),
                BoxCard("o7_or41", "OR41", "GDM", "Insulin & delivery timing"),
                BoxCard("o7_or43", "OR43", "Hyperemesis", "Investigations & Wernicke's"),
                BoxCard("o7_or51", "OR51", "Hyperemesis", "Management & termination"),
                BoxCard("o7_or18", "OR18", "Puerperium", "Physiological changes"),
                BoxCard("o7_or23", "OR23", "Puerperium", "Puerperal pyrexia causes"),
                BoxCard("o7_or24", "OR24", "Puerperium", "Puerperal sepsis mx"),
                BoxCard("o7_or28", "OR28", "Breast", "Lactation & engorgement"),
                BoxCard("o7_or34", "OR34", "Breast", "Mastitis vs abscess"),
                BoxCard("o7_or38", "OR38", "Puerperium", "Subinvolution causes"),
                BoxCard("o7_or45", "OR45", "Puerperium", "Postpartum contraception"),
                BoxCard("o7_o7a", "O(7)(a)", "GDM", "Macrosomia mechanism"),
                BoxCard("o7_o11", "O(11)", "Hyperemesis", "Ketoacidosis & thiamine"),
                BoxCard("o7_o24", "O(24)", "Puerperium", "Puerperal sepsis triad"),
                BoxCard("o7_o26", "O(26)", "Breast", "Breast abscess drainage"),
                BoxCard("o7_o33", "O(33)", "Puerperium", "Lochia & involution"),
                BoxCard("o7_o36a", "O(36)(a)", "GDM", "Hypoglycemia in newborn"),
                BoxCard("o7_o40a", "O(40)(a)", "Puerperium", "DVT / thromboembolism"),
                BoxCard("o7_o50", "O(50)", "Puerperium", "Postpartum psychosis")
            ),
            questions = listOf(
                VivaQuestion(
                    id = "o7_q1",
                    topicId = "o7_gdm_puerperium",
                    discipline = Discipline.OBSTETRICS,
                    title = "GDM Macrosomia & Hyperemesis",
                    question = "GDM macrosomia mechanism? Hyperemesis acidosis, neuro complication & termination indications?",
                    answer = "Macrosomia: Maternal hyperglycemia -> fetal hyperglycemia -> fetal hyperinsulinemia -> insulin acts as growth hormone -> fat & glycogen deposition. Hyperemesis: Starvation ketoacidosis; Neuro = Wernicke's encephalopathy (Vit B1 deficiency). Termination indications: Persistent jaundice, Wernicke's, retinal haemorrhage, refractory tachycardia/anuria.",
                    batchTag = "29th/30th",
                    examiners = listOf("Munni", "Arju")
                ),
                VivaQuestion(
                    id = "o7_q2",
                    topicId = "o7_gdm_puerperium",
                    discipline = Discipline.OBSTETRICS,
                    title = "Puerperal Sepsis Triad & Breast Abscess",
                    question = "Puerperal sepsis triad of antibiotics? Breast engorgement vs mastitis vs abscess?",
                    answer = "Sepsis triad: Ampicillin + Gentamicin + Metronidazole (covers Gram+, Gram-, Anaerobes). Breast: Engorgement (warm/cold compress, express milk, analgesics, continue feeding) -> Mastitis (aspiration = milk/clear, antibiotics) -> Breast abscess (aspiration = pus; Rx: Radial incision & drainage under GA).",
                    batchTag = "29th/30th",
                    examiners = listOf("Israt", "Arju")
                )
            )
        )
    )
}
