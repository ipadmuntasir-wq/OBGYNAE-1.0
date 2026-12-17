package com.example.data

object CasesAndBoardData {

    val longCases: List<LongCaseItem> = listOf(
        LongCaseItem(
            id = "lc_obs_normal_puerp",
            discipline = Discipline.OBSTETRICS,
            title = "Normal Puerperium (NVD / C/S)",
            subtitle = "Most Common Obstetrics Case",
            isMostCommon = true,
            diagnosisTemplate = "\"This is a case of [X]th postnatal/post-operative day of normal puerperium following [NVD / LUCS] due to [CPD / fetal distress / scar tenderness / placenta previa / severe PE...].\"",
            formatTraps = listOf(
                "Start from delivery/labour day & postnatal days — NO ANC history!",
                "Never say \"due to post-dated pregnancy\" alone — say \"due to CPD / fetal distress in a post-dated pregnancy\"!"
            ),
            checklist = listOf(
                "np_1" to "Afebrile & stable vitals",
                "np_2" to "Uterus involuting properly",
                "np_3" to "Healthy lochia (no foul smell)",
                "np_4" to "Normal breast, bladder & bowel",
                "np_5" to "Healthy C/S wound / episiotomy"
            ),
            crossQuestions = listOf(
                LongCaseCrossQa("np_q1", "Why normal puerperium?", "Afebrile, vitals stable, uterus involuting properly, healthy lochia, normal breast/bladder/bowel, healthy wound."),
                LongCaseCrossQa("np_q2", "Involution milestones?", "Delivery = just below umbilicus; 1 wk = midway umbilicus-symphysis; 2 wks = pelvic organ; 6 wks = normal size. All organs involute EXCEPT Breast."),
                LongCaseCrossQa("np_q3", "Lochia timeline?", "Rubra (red, D1-4) -> Serosa (pink, D5-9) -> Alba (white, D10-15). Scanty/absent = lochiometra/obstruction; Foul-smelling = sepsis."),
                LongCaseCrossQa("np_q4", "Discharge labs & postnatal visits?", "Labs: Hb%, Urine R/E, RBS (if GDM), BP check. Visits: 1st within 24h, 2nd at 3rd day, 3rd at 7-14 days, 4th at 6 weeks."),
                LongCaseCrossQa("np_q5", "Contraception in puerperium?", "POP for 6 months (does not suppress lactation). Switch to OCP after 6 months because baby starts weaning/complementary food! PPIUCD within 48 hrs or 6 wks. Completed family -> Tubal ligation or Vasectomy (vasectomy is easier!).")
            )
        ),
        LongCaseItem(
            id = "lc_obs_abnormal_puerp",
            discipline = Discipline.OBSTETRICS,
            title = "Abnormal Puerperium (SSI / Pyrexia / PE-HELLP)",
            subtitle = "Wound Swab, Granulation Tissue & Secondary Suture Drill",
            isMostCommon = false,
            diagnosisTemplate = "\"12th/14th/21st POD of abnormal puerperium following LUCS due to [indication] associated with surgical site infection / puerperal pyrexia.\"",
            formatTraps = listOf(
                "Identify predisposing factors locally: Anemia, PROM, emergency C/S, poor hygiene."
            ),
            checklist = listOf(
                "ap_1" to "Broad-spectrum Abx + wound swab C/S",
                "ap_2" to "Specific Abx after 72h",
                "ap_3" to "Daily dressing -> granulation (~5-7d)",
                "ap_4" to "Secondary suture -> out in 10-14d"
            ),
            crossQuestions = listOf(
                LongCaseCrossQa("ap_q1", "SSI management steps?", "Broad-spectrum Abx + wound swab for C/S -> specific Abx after 72h -> daily dressing until granulation tissue appears (~5-7 days: pink/red, granular, bleeds on touch, no slough) -> secondary suture -> remove suture after 10-14 days."),
                LongCaseCrossQa("ap_q2", "Routine C/S stitch off & catheter off?", "Stitch off: Routine C/S = Day 7. Catheter off: Routine C/S = 24 hrs (longer if obstructed labour/bladder injury).")
            )
        ),
        LongCaseItem(
            id = "lc_obs_anc",
            discipline = Discipline.OBSTETRICS,
            title = "Antenatal Cases (PROM + UTI / Anaemia / Thalassemia / Anencephaly)",
            subtitle = "Ward Examination Checklist & Hematology/NTD Traps",
            isMostCommon = false,
            diagnosisTemplate = "\"Mrs. [X], [age], primi/multigravida at [Y] weeks of gestation presented with [chief complaint] — a case of [PROM + UTI / Anaemia / Thalassemia trait / Anencephaly].\"",
            formatTraps = listOf(
                "Always take verbal permission before touching the patient.",
                "Do not let your ward patient leave before your viva ends!"
            ),
            checklist = listOf(
                "anc_1" to "SFH (Symphysio-fundal height)",
                "anc_2" to "Obstetrical Grips (Fundal, Lateral, Pelvic)",
                "anc_3" to "FHR (Fetal Heart Rate)",
                "anc_4" to "Anemia, Jaundice & Edema"
            ),
            crossQuestions = listOf(
                LongCaseCrossQa("anc_q1", "RBC normal, Hb low, Ferritin high -> D/D?", "Thalassemia (Definitive ix: Hb electrophoresis) or Anaemia of chronic disease."),
                LongCaseCrossQa("anc_q2", "Thalassemia in pregnancy mx?", "Avoid routine iron unless iron-deficient; give Folic acid 5 mg/day; avoid Desferrioxamine in 1st trimester; plan hospital delivery with blood ready."),
                LongCaseCrossQa("anc_q3", "Anencephaly definition & mx?", "Absence of cranial vault & cerebral hemispheres (NTD due to folate deficiency). Incompatible with life (unlike hydrocephalus, which may survive with shunt). Terminate via Misoprostol / Induction.")
            )
        ),
        LongCaseItem(
            id = "lc_gyn_abortion",
            discipline = Discipline.GYNAECOLOGY,
            title = "Incomplete / Complete / Threatened / Missed Abortion",
            subtitle = "Most Common Gynae Case — MR Kit, Perforation Drill & PAC",
            isMostCommon = true,
            diagnosisTemplate = "\"This is a case of [complete / incomplete / threatened / missed] abortion at [X] weeks of gestation (spontaneous / induced) [following D&E&C / MVA].\"",
            formatTraps = listOf(
                "NEVER say \"I will manage a large uterine perforation myself\" -> Call senior / expert hand!",
                "NEVER discharge an incomplete abortion patient before complete evacuation.",
                "Write a FULL written Rx (Arju Mam checks this strictly!)."
            ),
            checklist = listOf(
                "ga_1" to "Ask about MR/MM kit (Mifepristone + Misoprostol)",
                "ga_2" to "Check cervical os status (open vs closed)",
                "ga_3" to "Check if USG cavity empty vs retained",
                "ga_4" to "Include 3-pillar PAC counseling"
            ),
            crossQuestions = listOf(
                LongCaseCrossQa("ga_q1", "Induced? MR kit / MM kit details?", "Mifepristone 200 mg Day 1 (blocks progesterone, detaches decidua/placenta) + Misoprostol 800 mcg 24-48 hrs later (uterine contraction)."),
                LongCaseCrossQa("ga_q2", "Complete vs Incomplete abortion?", "Complete: bleeding stopped, pain subsided, os closed, uterus firm & normal size, USG empty cavity. Incomplete: persistent bleeding/pain, os open, products felt/retained on USG."),
                LongCaseCrossQa("ga_q3", "Threatened abortion written Rx?", "Full written Rx: Bed rest, Dydrogesterone/Progesterone, analgesics/tocolytic (Salbutamol = beta2-agonist), avoid coitus."),
                LongCaseCrossQa("ga_q4", "D&E&C Perforation Drill (CRITICAL)?", "Recognize: Instrument goes beyond expected uterocervical length, sudden loss of resistance, patient cries out in pain, fat/omentum/gut seen at os. Small perforation (sound/dilator, stable): Stop, IV Abx, uterotonic, observe 24-48h. Large perforation / sponge holding forceps / gut injury: Call senior / Expert hand for Laparotomy!"),
                LongCaseCrossQa("ga_q5", "3 Pillars of PAC Therapy?", "1) Emergency treatment of incomplete abortion/complications, 2) Family planning counselling & contraception, 3) Counselling & linkage to reproductive health/STI/preconception services."),
                LongCaseCrossQa("ga_q6", "Post-abortion advice?", "Abstinence 15 days; next pregnancy after 3-6 months; iron + folic acid; preconceptional cervical cerclage at 14 wks if incompetent os; rule out SLE if recurrent!")
            )
        ),
        LongCaseItem(
            id = "lc_gyn_prolapse",
            discipline = Discipline.GYNAECOLOGY,
            title = "Genital Prolapse (2nd Degree / Cystocele)",
            subtitle = "Get Above Swelling Test, Uterine Supports & Fothergill vs Ward Mayo",
            isMostCommon = false,
            diagnosisTemplate = "\"This is a case of [2nd degree / 3rd degree] uterovaginal prolapse with [cystocele / rectocele / decubitus ulcer].\"",
            formatTraps = listOf(
                "Perform Get Above the Swelling test accurately during demonstration."
            ),
            checklist = listOf(
                "gp_1" to "Get above the swelling test",
                "gp_2" to "Cough impulse (stress incontinence)",
                "gp_3" to "Check decubitus ulcer & pack if needed"
            ),
            crossQuestions = listOf(
                LongCaseCrossQa("gp_q1", "2nd vs 3rd degree prolapse?", "2nd degree: cervix protrudes outside introitus while uterine body stays inside (Get above swelling test POSITIVE — fingers cannot meet above swelling). 3rd degree (Procidentia): entire uterus outside introitus (test NEGATIVE — fingers meet above uterus!)."),
                LongCaseCrossQa("gp_q2", "Supports of Uterus?", "Primary ligaments (Mackenrodt's/Cardinal, Uterosacral, Pubocervical); Pelvic floor (Levator ani, Perineal body, Urogenital diaphragm)."),
                LongCaseCrossQa("gp_q3", "Surgeries & complication?", "Young desiring fertility -> Fothergill's (Manchester); Completed family -> Ward Mayo's Vaginal Hysterectomy + PFR; Cystocele alone -> Anterior Colporrhaphy. Long-term complication -> Vault prolapse.")
            )
        ),
        LongCaseItem(
            id = "lc_gyn_fibroid_ovarian",
            discipline = Discipline.GYNAECOLOGY,
            title = "Fibroid Uterus & Ovarian Tumour",
            subtitle = "Groove Sign, Granulosa Cell, Histopathology & GI Scope Workup",
            isMostCommon = false,
            diagnosisTemplate = "\"This is a case of [fibroid uterus / benign or malignant ovarian tumour] presented with [lower abdominal lump / menorrhagia / vague GI symptoms].\"",
            formatTraps = listOf(
                "NEVER forget biopsy & histopathology after ovarian tumour surgery (write in case!)."
            ),
            checklist = listOf(
                "gfo_1" to "Check Groove sign & mobility with cervix",
                "gfo_2" to "Ascites & shifting dullness",
                "gfo_3" to "Write post-OT biopsy & histopathology"
            ),
            crossQuestions = listOf(
                LongCaseCrossQa("gfo_q1", "Fibroid vs Ovarian?", "Groove sign present in Ovarian tumour; fibroid moves with cervix."),
                LongCaseCrossQa("gfo_q2", "Malignant Ovarian Tumour Traps (Arju Mam)?", "First symptoms: Anemia, anorexia, malaise, weakness (NOT lump/pain!). Hormone-interfering tumour: Granulosa cell tumour (releases oestrogen -> irregular bleeding). Post-OT step: Send specimen for biopsy & histopathology. Metastasis workup: CXR, USG/CT, Endoscopy & Colonoscopy (rule out Krukenberg GI primary).")
            )
        )
    )

    val traps: List<VivaTrap> = listOf(
        VivaTrap("t1", 1, "Write ANC history in a Puerperium long case.", "Start directly from delivery/labour day and postnatal days.", "Puerperium Case"),
        VivaTrap("t2", 2, "Say C/S was done just \"due to post-dated pregnancy\".", "Say \"due to CPD / fetal distress / failed induction in a post-dated pregnancy\".", "Indication"),
        VivaTrap("t3", 3, "Include \"clamp, cut, divide cord\" when reciting AMTSL steps.", "Stick strictly to Uterotonic, Controlled Cord Traction, and Uterine Massage.", "AMTSL"),
        VivaTrap("t4", 4, "Say \"I will manage a large uterine perforation myself\".", "Say \"Stop procedure, stabilize, and call senior / expert hand for laparotomy.\"", "D&E&C Safety"),
        VivaTrap("t5", 5, "Discharge an incomplete abortion patient before complete evacuation.", "Ensure complete evacuation (MVA/D&E&C) and stable vitals before discharge.", "Abortion Mx"),
        VivaTrap("t6", 6, "Give Anti-D if the baby is already affected / Direct Coombs positive.", "Check cord blood DCT first; omit Anti-D if baby is DCT positive.", "Rh-Negative"),
        VivaTrap("t7", 7, "Give Ergometrine after delivering the 1st twin.", "Wait until the 2nd twin is delivered; ergometrine traps the 2nd twin!", "Twins"),
        VivaTrap("t8", 8, "Do Ventouse in fetal distress or heavy caput.", "Use Forceps — ventouse takes longer and slips/worsens caput.", "Assisted VD"),
        VivaTrap("t9", 9, "Forget SLE in recurrent abortion or Granulosa cell tumour in bleeding ovarian mass.", "Always list SLE/APS in 2nd trimester loss & Granulosa cell in oestrogenic mass.", "Must-Say D/D"),
        VivaTrap("t10", 10, "Forget biopsy & histopathology after ovarian tumour surgery.", "Explicitly state & write: Send resected specimen for biopsy & histopathology.", "Ovarian OT"),
        VivaTrap("t11", 11, "Write an incomplete Rx in Long Case (especially for Arju Mam!).", "Write complete drugs, doses, frequency, duration, and advice.", "Long Case Rx"),
        VivaTrap("t12", 12, "Let your ward patient leave before viva ends or touch without permission.", "Always take verbal permission before touching and keep patient available.", "Ward Etiquette")
    )

    val examiners: List<ExaminerProfile> = listOf(
        ExaminerProfile(
            id = "ex_munni",
            name = "Munni Mam",
            tagline = "Tests pure clinical logic even without looking at the patient",
            favoriteTopics = listOf("Endocrinology & Ovulation (Day 21 Progesterone, BBT, AMH, Spinnbarkeit)", "OCP doses & breakthrough bleeding", "MgSO4 (loading vs maintenance, narrow therapeutic index, antidote)", "Placenta exam & Monozygotic twin fingerprints", "Septic abortion grades", "Endometrial Ca vs Decubitus ulcer"),
            boardTip = "Think out loud logically and link physiology to pharmacology.",
            searchKey = "Munni"
        ),
        ExaminerProfile(
            id = "ex_israt",
            name = "Israt Mam",
            tagline = "Gives helpful hints if you stay calm — exact drugs & durations matter",
            favoriteTopics = listOf("1st-trimester USG must-hear checklist", "Exact Drug Names & Durations (endometriosis, preterm steroids + MgSO4 neuroprotection)", "Traumatic PPH & IUD -> DIC", "Gas under right dome of diaphragm", "MVA complications / AKI & Breast abscess"),
            boardTip = "Never guess vague durations; state exact mg and days/months.",
            searchKey = "Israt"
        ),
        ExaminerProfile(
            id = "ex_arju",
            name = "Arju Mam",
            tagline = "Checks full written Rx & surgical prerequisites",
            favoriteTopics = listOf("Fibroid & Myomectomy (prerequisites, groove sign, vasopressin, red degeneration)", "Prolapse (get above the swelling test)", "Episiotomy & D&C perforation", "SSI granulation tissue days", "Thalassemia / Anemia & Malignant ovarian tumour first symptoms"),
            boardTip = "Double-check your written Long Case Rx and post-OT histopathology line.",
            searchKey = "Arju"
        ),
        ExaminerProfile(
            id = "ex_daisy",
            name = "Daisy Mam",
            tagline = "Focused on practical obstetrics & puerperium transitions",
            favoriteTopics = listOf("POP vs OCP switch at 6 months (weaning)", "Pre-eclampsia", "Breech (Burns-Marshall, Malar flexion)", "Abruptio vs Placenta Praevia"),
            boardTip = "Clearly explain the 'why' behind weaning at 6 months & breech timing.",
            searchKey = "Daisy"
        ),
        ExaminerProfile(
            id = "ex_nipa",
            name = "Nipa Mam",
            tagline = "Precision terms in PCOS & young ovarian tumours",
            favoriteTopics = listOf("PCOS (baldness as androgenic feature, new name, LOD)", "Dysgerminoma in unmarried girl", "2nd POD complications"),
            boardTip = "Say 'baldness' for PCOS androgenic clue and fertility-sparing for Dysgerminoma.",
            searchKey = "Nipa"
        ),
        ExaminerProfile(
            id = "ex_external",
            name = "External Mam",
            tagline = "Sticks closely to Box Cards & modern clinical updates",
            favoriteTopics = listOf("Official Box Cards (GR/G/OR/O)", "Inverted Pyramid ANC model", "Pooling sign in PROM", "Preterm KMC/APGAR & Anaesthesia types"),
            boardTip = "Keep answers crisp, box-card structured, and quote cutoffs confidently.",
            searchKey = "External"
        )
    )

    val formulas: List<FormulaItem> = listOf(
        FormulaItem("f1", "Obstetric Cutoffs", "Viability Cutoff", "28 weeks", "<28w = Abortion; >=28w = IUD/Stillbirth"),
        FormulaItem("f2", "Obstetric Cutoffs", "True Labour Pain", ">40 sec, >3 / 10 min", "With progressive cervical dilatation"),
        FormulaItem("f3", "Obstetric Cutoffs", "Normal AFI", "5 - 24 cm", "Liquor volume 800 - 1000 ml"),
        FormulaItem("f4", "Obstetric Cutoffs", "Normal APGAR", "7 - 10", "Term birth weight: 2.5 - 4.0 kg"),
        FormulaItem("f5", "Obstetric Cutoffs", "Fetal Kick Cutoff", "<10 in 12 hrs", "DFMC warning sign"),
        FormulaItem("f6", "Obstetric Cutoffs", "Scalp Blood pH Acidosis", "<7.20", "Confirmatory test for fetal distress"),

        FormulaItem("f7", "Ectopic & EC", "Ectopic Expectant hCG", "<1000 IU/L", "With >50% serial drop, asymptomatic"),
        FormulaItem("f8", "Ectopic & EC", "Ectopic MTX Dose", "50 mg/m2 or 1 mg/kg IM", "Unruptured <3.5-4 cm, no cardiac activity"),
        FormulaItem("f9", "Ectopic & EC", "Cu-T Emergency Contraception", "Within 5 days", "Also Yuzpe 4+4 OCP 12h apart / LNG 1.5 mg"),

        FormulaItem("f10", "PE & Eclampsia", "MgSO4 Loading (Pritchard)", "14 g Total", "4g IV (8ml 50% + 12ml NS/DW) + 10g IM (5g each buttock)"),
        FormulaItem("f11", "PE & Eclampsia", "MgSO4 Maintenance", "5 g IM q4h", "Check Knee Jerk, RR >=16/min, Urine Output >=30 ml/hr"),
        FormulaItem("f12", "PE & Eclampsia", "MgSO4 Antidote", "10% Ca Gluconate 10 ml IV", "Slow IV; therapeutic 4-7 mEq/L, toxic >12"),
        FormulaItem("f13", "PE & Eclampsia", "Labetalol IV Regimen", "20 -> 40 -> 80 mg IV", "Repeat every 10-15 min for severe HTN"),
        FormulaItem("f14", "PE & Eclampsia", "Neuroprotection (<32w)", "MgSO4", "Before preterm delivery <32 weeks"),
        FormulaItem("f15", "PE & Eclampsia", "Fetal Lung Maturity (<34w)", "Dexa 6 mg IM q12h x 4", "Or Betamethasone 12 mg IM q24h x 2"),

        FormulaItem("f16", "Gynae & Chemo", "Day 21 Progesterone", ">10 ng/ml", "Confirms ovulation"),
        FormulaItem("f17", "Gynae & Chemo", "Menopause Definition", "12 months amenorrhoea", "Retrospective clinical diagnosis"),
        FormulaItem("f18", "Gynae & Chemo", "Abstinence Post-Abortion", "15 days", "Next pregnancy after 3-6 months"),
        FormulaItem("f19", "Gynae & Chemo", "Contraception Lifespans", "Cu-T 10y | Mirena/Jadelle 5y", "Implanon 3y | DMPA 3m | NET-EN 2m"),
        FormulaItem("f20", "Gynae & Chemo", "Pre-Chemo Cutoffs", "Hb>=10 | WBC>=3-4k | Plt>=100k", "Check CBC, LFT, RFT, CXR before MTX"),

        FormulaItem("f21", "SSI, Rh & BD Stats", "SSI Timeline", "Swab 72h -> Gran 5-7d -> Out 10-14d", "Routine C/S stitch off Day 7; catheter 24h"),
        FormulaItem("f22", "SSI, Rh & BD Stats", "Rh Sensitization & Anti-D", "0.1 ml | 300 mcg IM <=72h", "Skip Anti-D if cord blood DCT positive!"),
        FormulaItem("f23", "SSI, Rh & BD Stats", "BD MMR & SDG Target", "121 (UNICEF '23) / 73.2 ('25)", "SDG <70 by 2030; #1 cause: PPH")
    )
}
