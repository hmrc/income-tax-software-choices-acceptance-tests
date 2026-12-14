/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.test.ui.specs

import uk.gov.hmrc.test.ui.pages.*
import uk.gov.hmrc.test.ui.pages.AccountingPeriodPage.AccountingPeriod.SixthToFifth
import uk.gov.hmrc.test.ui.pages.AdditionalIncomePage.AdditionalIncome
import uk.gov.hmrc.test.ui.pages.AdditionalIncomePage.AdditionalIncome.TrustsOrEstates
import uk.gov.hmrc.test.ui.pages.BusinessIncomePage.BusinessIncome.{ForeignProperty, SelfEmployment, UKProperty}
import uk.gov.hmrc.test.ui.pages.HowYouFindSoftwarePage.JourneyType.Check
import uk.gov.hmrc.test.ui.pages.OtherItemsPage.OtherItems
import uk.gov.hmrc.test.ui.pages.OtherItemsPage.OtherItems.{AveragingRelief, ResidenceAndFigRegime, StudentLoan}
import uk.gov.hmrc.test.ui.pages.UserTypePage.UserType.{Agent, SoleTraderOrLandlord}

class CheckJourneySpec extends BaseSpec {

  Feature("Check journey") {
    Scenario("User checks fully compatible software") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select 'Check' and click continue")
      HowYouFindSoftwarePage.selectJourney(HowYouFindSoftwarePage.JourneyType.Check)

      And("I type in my software name 'vendor 05'  and click continue")
      EnterSoftwareNamePage.enterAndSelectSoftwareName("vendor 05")
      EnterSoftwareNamePage.submitPage()

      And("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(SelfEmployment, UKProperty, ForeignProperty))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(AdditionalIncome.NoneOfThese))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(OtherItems.NoneOfThese))

      And("I select my accounting period and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth))

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.submitPage()

      Then("I am on the fully compatible page")
      FullyCompatiblePage.onPage()
    }

    Scenario("User checks partially compatible software") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select 'Check' and click continue")
      HowYouFindSoftwarePage.selectJourney(HowYouFindSoftwarePage.JourneyType.Check)

      And("I type in my software name 'vendor 04'  and click continue")
      EnterSoftwareNamePage.enterAndSelectSoftwareName("vendor 04")
      EnterSoftwareNamePage.submitPage()

      And("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(SelfEmployment, UKProperty, ForeignProperty))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(AdditionalIncome.NoneOfThese))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(OtherItems.NoneOfThese))

      And("I select my accounting period and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth))

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.submitPage()

      Then("I am on the partly compatible page")
      PartiallyCompatiblePage.onPage()
    }

    Scenario("User checks software that is compatible for quarterly updates only") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select 'Check' and click continue")
      HowYouFindSoftwarePage.selectJourney(HowYouFindSoftwarePage.JourneyType.Check)

      And("I type in my software name 'vendor 02'  and click continue")
      EnterSoftwareNamePage.enterAndSelectSoftwareName("vendor 02")
      EnterSoftwareNamePage.submitPage()

      And("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(SelfEmployment, UKProperty, ForeignProperty))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(AdditionalIncome.NoneOfThese))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(OtherItems.NoneOfThese))

      And("I select my accounting period and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth))

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.submitPage()

      Then("I am on the compatible for quarterly updates only page")
      QuarterlyUpdatesOnlyPage.onPage()

    }

    Scenario("User checks not compatible software") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select 'Check' and click continue")
      HowYouFindSoftwarePage.selectJourney(HowYouFindSoftwarePage.JourneyType.Check)

      And("I type in my software name 'vendor 01'  and click continue")
      EnterSoftwareNamePage.enterAndSelectSoftwareName("vendor 01")
      EnterSoftwareNamePage.submitPage()

      And("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(SelfEmployment, UKProperty, ForeignProperty))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(AdditionalIncome.NoneOfThese))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(OtherItems.NoneOfThese))

      And("I select my accounting period and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth))

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.submitPage()

      Then("On the software not compatible page I click the 'find compatible software' button")
      NotCompatiblePage.onPage()
      NotCompatiblePage.submitPage()
      SoftwareResultsPage.onPage()
    }

    Scenario("User checks software and is told that they need additional software") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      When("I select 'Check if my current software is compatible' and click continue")
      HowYouFindSoftwarePage.selectJourney(HowYouFindSoftwarePage.JourneyType.Check)

      And("I type in my software name as 'Google Sheets' and click continue")
      EnterSoftwareNamePage.enterAndSelectSoftwareName("Google Sheets")
      EnterSoftwareNamePage.submitPage()

      And("I should be taken to the You will need Additional Software page")
      NeedAdditionalSoftwarePage.submitPage()

      Then("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)
    }

    Scenario("User checks and their software is not listed") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      When("I select 'Check if my current software is compatible' and click continue")
      HowYouFindSoftwarePage.selectJourney(HowYouFindSoftwarePage.JourneyType.Check)

      And("I type in an unlisted software name 'Vendor11' and click on My software is not listed")
      EnterSoftwareNamePage.clickSoftwareNotListed()

      And("I should be directed to the no software listed static page")
      NoSoftwareListedPage.submitPage()

      Then("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

    }

    Scenario("User checks and their software is in development") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      When("I select 'Check if my current software is compatible' and click continue")
      HowYouFindSoftwarePage.selectJourney(HowYouFindSoftwarePage.JourneyType.Check)

      And("I type in my software name as 'Maybe Vendor' and click continue")
      EnterSoftwareNamePage.enterAndSelectSoftwareName("Maybe Vendor")
      EnterSoftwareNamePage.submitPage()

      And("I should be directed to the software in development static page")
      SoftwareInDevelopmentPage.submitPage()

      Then("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)
    }

    Scenario("User changes user answers") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select the 'Check' option and click continue")
      HowYouFindSoftwarePage.selectJourney(Check)

      And("I select 'Vendor 3' and click continue")
      EnterSoftwareNamePage.enterAndSelectSoftwareName("vendor 03")
      EnterSoftwareNamePage.submitPage()

      And("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(UKProperty))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(AdditionalIncome.NoneOfThese))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(StudentLoan))

      And("I select my accounting period and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth))
      CheckYourAnswersPage.onPage()

      And("On the CYA page, I can change the product to future product")
      CheckYourAnswersPage.assertSoftwareNameAnswer("vendor 03")
      CheckYourAnswersPage.clickChangeSoftwareName()
      EnterSoftwareNamePage.enterAndSelectSoftwareName("Maybe Vendor")
      EnterSoftwareNamePage.submitPage()
      SoftwareInDevelopmentPage.onPage()
      SoftwareInDevelopmentPage.submitPage()
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.assertSoftwareNameAnswer("Maybe Vendor")

      And("On the CYA page, I can change the product to a spreadsheet product")
      CheckYourAnswersPage.clickChangeSoftwareName()
      EnterSoftwareNamePage.enterAndSelectSoftwareName("WPS Spreadsheets")
      EnterSoftwareNamePage.submitPage()
      NeedAdditionalSoftwarePage.onPage()
      NeedAdditionalSoftwarePage.submitPage()
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.assertSoftwareNameAnswer("WPS Spreadsheets")

      And("On the CYA page, I can select my software is not listed")
      CheckYourAnswersPage.clickChangeSoftwareName()
      EnterSoftwareNamePage.clickSoftwareNotListed()
      NoSoftwareListedPage.onPage()
      NoSoftwareListedPage.submitPage()
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.assertSoftwareNameAnswer("Software not listed")

      And("On the CYA page, I can change the selected product answer to 'vendor 03'")
      CheckYourAnswersPage.clickChangeSoftwareName()
      EnterSoftwareNamePage.enterAndSelectSoftwareName("vendor 03")
      EnterSoftwareNamePage.submitPage()
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.assertSoftwareNameAnswer("vendor 03")

      And("I select 'confirm and continue'")
      CheckYourAnswersPage.submitPage()

      Then("I am on the fully compatible page")
      FullyCompatiblePage.onPage()
    }

    Scenario("User checks software when requiring a new non-mandated income type") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select 'Check' and click continue")
      HowYouFindSoftwarePage.selectJourney(HowYouFindSoftwarePage.JourneyType.Check)

      And("I type in my software name 'vendor 09'  and click continue")
      EnterSoftwareNamePage.enterAndSelectSoftwareName("vendor 09")
      EnterSoftwareNamePage.submitPage()

      And("I select 'I’m an agent working on behalf of a client' and click continue")
      UserTypePage.selectUserType(Agent)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(SelfEmployment, UKProperty, ForeignProperty))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(TrustsOrEstates))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(AveragingRelief, ResidenceAndFigRegime))

      And("I select my accounting period and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth))

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.submitPage()

      Then("I am on the to be confirmed check page")
      ToBeConfirmedCheckPage.onPage()
    }
  }
}
