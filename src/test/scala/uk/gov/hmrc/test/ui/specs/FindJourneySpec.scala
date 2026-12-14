/*
 * Copyright 2025 HM Revenue & Customs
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
import uk.gov.hmrc.test.ui.pages.AccountingPeriodPage.AccountingPeriod.*
import uk.gov.hmrc.test.ui.pages.AdditionalIncomePage.AdditionalIncome
import uk.gov.hmrc.test.ui.pages.AdditionalIncomePage.AdditionalIncome.*
import uk.gov.hmrc.test.ui.pages.BusinessIncomePage.BusinessIncome.*
import uk.gov.hmrc.test.ui.pages.HowYouFindSoftwarePage.JourneyType.Find
import uk.gov.hmrc.test.ui.pages.OtherItemsPage.OtherItems
import uk.gov.hmrc.test.ui.pages.OtherItemsPage.OtherItems.*
import uk.gov.hmrc.test.ui.pages.UserTypePage.UserType.{Agent, SoleTraderOrLandlord}

class FindJourneySpec extends BaseSpec {

  Feature("Find journey") {

    Scenario("Individual answers pre-search questions and finds information about software vendors") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select the 'Find' option and click continue")
      HowYouFindSoftwarePage.selectJourney(Find)

      And("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(SelfEmployment))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(UkInterest))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(PrivatePensionContributions))

      And("I select my accounting period and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth))

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.submitPage()

      And("On the software results page I select a preference filter")
      SoftwareResultsPage.onPage(isUnguided = false)
      SoftwareResultsPage.checkVendorDisplayed(vendor = "05", expected = true)
      SoftwareResultsPage.selectPreferenceFilters(Seq("VAT"))
      SoftwareResultsPage.onPage(isUnguided = false)
      SoftwareResultsPage.checkVendorDisplayed(vendor = "05", expected = false)

      And("On the software results page I clear all preference filters")
      SoftwareResultsPage.clearFilters()
      SoftwareResultsPage.onPage(isUnguided = false)
      SoftwareResultsPage.checkVendorDisplayed(vendor = "05", expected = true)

      And("On the software results page I select the first vendor")
      SoftwareResultsPage.selectVendorLink(1)

      Then("I am on the product details page")
      ProductDetailsPage.onPage()
    }

    Scenario("Agent answers pre-search questions and finds information about software vendors") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select the 'Find' option and click continue")
      HowYouFindSoftwarePage.selectJourney(Find)

      When("I select 'I’m an agent working on behalf of a client' and click continue")
      UserTypePage.selectUserType(Agent)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(UKProperty))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(UkDividends))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(ConstructionIndustryScheme))

      And("I select my two accounting periods and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth, FirstToThirtyFirst))

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.submitPage()

      And("On the software results page I select a preference filter")
      SoftwareResultsPage.onPage(isUnguided = false)
      SoftwareResultsPage.checkVendorDisplayed(vendor = "06", expected = true)
      SoftwareResultsPage.selectPreferenceFilters(Seq("Bridging"))
      SoftwareResultsPage.onPage(isUnguided = false)
      SoftwareResultsPage.checkVendorDisplayed(vendor = "06", expected = true)

      And("On the software results page I clear all preference filters")
      SoftwareResultsPage.clearFilters()
      SoftwareResultsPage.onPage(isUnguided = false)
      SoftwareResultsPage.checkVendorDisplayed(vendor = "06", expected = true)

      And("On the software results page I select the first vendor")
      SoftwareResultsPage.selectVendorLink(1)

      Then("I am on the product details page")
      ProductDetailsPage.onPage()
    }

    Scenario("Individual has a non aligned accounting period") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select the 'Find' option and click continue")
      HowYouFindSoftwarePage.selectJourney(Find)

      And("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(SelfEmployment))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(AdditionalIncome.NoneOfThese))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(OtherItems.NoneOfThese))

      And("I select my two accounting periods and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth, DifferentAccountingPeriod))

      And("On the accounting period not aligned page I click continue")
      AccountingPeriodNotAlignedPage.onPage()
      AccountingPeriodNotAlignedPage.submitPage()

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.submitPage()

      Then("I am the software results page")
      SoftwareResultsPage.onPage(isUnguided = false)
    }

    Scenario("Individual selects options which results in no all-in-one software and they click Finish") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select the 'Find' option and click continue")
      HowYouFindSoftwarePage.selectJourney(Find)

      And("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(SelfEmployment, UKProperty, ForeignProperty))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(UkInterest, ForeignInterest))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(PrivatePensionContributions))

      And("I select my accounting period and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(FirstToThirtyFirst))

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.submitPage()

      And("I am on the zero results page and click finish")
      ZeroResultsPage.finish()

      Then("I am on the session expired page")
      SessionExpiredPage.onPage()
    }

    Scenario("User changes user answers") {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select the 'Find' option and click continue")
      HowYouFindSoftwarePage.selectJourney(Find)

      And("I select 'I’m a sole trader, a landlord or both' and click continue")
      UserTypePage.selectUserType(SoleTraderOrLandlord)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(SelfEmployment))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(AdditionalIncome.NoneOfThese))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(StudentLoan))

      And("I select my accounting period and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth))
      CheckYourAnswersPage.onPage()

      And("On the CYA page, I can change my user type answer to 'Agent'")
      CheckYourAnswersPage.assertUserTypeAnswer("Sole trader, landlord or both")
      CheckYourAnswersPage.clickChangeUserType()
      UserTypePage.selectUserType(Agent)
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.assertUserTypeAnswer("Agent")

      And("On the CYA page, I can change my business incomes answer to 'UK Property'")
      CheckYourAnswersPage.assertBusinessIncomesAnswer("Being self-employed as a sole trader")
      CheckYourAnswersPage.clickChangeBusinessIncomes()
      BusinessIncomePage.selectBusinessIncomes(Seq(UKProperty))
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.assertBusinessIncomesAnswer("Renting out a UK property")

      And("On the CYA page, I can change my additional incomes answer to 'UK interest'")
      CheckYourAnswersPage.assertAdditionalIncomesAnswer("None selected")
      CheckYourAnswersPage.clickChangeAdditionalIncomes()
      AdditionalIncomePage.selectAdditionalIncomes(Seq(UkInterest))
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.assertAdditionalIncomesAnswer("UK interest")

      And("On the CYA page, I can change my other items answer to 'None of these'")
      CheckYourAnswersPage.assertOtherItemsAnswer("Student loan")
      CheckYourAnswersPage.clickChangeOtherItems()
      OtherItemsPage.selectOtherItems(Seq(OtherItems.NoneOfThese))
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.assertOtherItemsAnswer("None selected")

      And("On the CYA page, I can change my accounting period answer to '1 April to 31 March'")
      CheckYourAnswersPage.assertAccountingPeriodAnswer("6 April to 5 April")
      CheckYourAnswersPage.clickChangeAccountingPeriod()
      AccountingPeriodPage.selectAccountingPeriods(Seq(FirstToThirtyFirst))
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.assertAccountingPeriodAnswer("1 April to 31 March")

      And("I select 'confirm and continue'")
      CheckYourAnswersPage.submitPage()

      Then("I am on the software results page")
      SoftwareResultsPage.onPage(isUnguided = false)
    }

    Scenario(
      "Agent selects non-mandated income types, see the interstitial page, then finds information about software vendors"
    ) {

      Given("I navigate to the index route")
      IndexPage.goTo()

      And("I select the 'Find' option and click continue")
      HowYouFindSoftwarePage.selectJourney(Find)

      When("I select 'I’m an agent working on behalf of a client' and click continue")
      UserTypePage.selectUserType(Agent)

      When("I select my business income sources and click continue")
      BusinessIncomePage.selectBusinessIncomes(Seq(UKProperty))

      And("I select my additional income sources and click continue")
      AdditionalIncomePage.selectAdditionalIncomes(Seq(TrustsOrEstates))

      And("I select my other income sources and click continue")
      OtherItemsPage.selectOtherItems(Seq(AveragingRelief, ResidenceAndFigRegime))

      And("I select my two accounting periods and click continue")
      AccountingPeriodPage.selectAccountingPeriods(Seq(SixthToFifth, FirstToThirtyFirst))

      And("On the CYA page I click confirm and continue")
      CheckYourAnswersPage.onPage()
      CheckYourAnswersPage.submitPage()

      And("I am on the to be confirmed find page and continue")
      ToBeConfirmedFindPage.onPage()
      ToBeConfirmedFindPage.submitPage()

      Then("On the software results page")
      SoftwareResultsPage.onPage(isUnguided = false)
    }

  }
}
