package app.plugbrain.android.di

import app.plugbrain.android.challenges.Challenge
import app.plugbrain.android.challenges.addition.AdditionFiveDigitsChallenge
import app.plugbrain.android.challenges.addition.AdditionFourDigitsChallenge
import app.plugbrain.android.challenges.addition.AdditionOneAndTwoDigitsChallenge
import app.plugbrain.android.challenges.addition.AdditionPlusZeroOrOneChallenge
import app.plugbrain.android.challenges.addition.AdditionThreeDigitsChallenge
import app.plugbrain.android.challenges.addition.AdditionTwoDigitsCarryFreeChallenge
import app.plugbrain.android.challenges.addition.AdditionTwoDigitsWithCarryChallenge
import app.plugbrain.android.challenges.addition.AdditionUnderFiveChallenge
import app.plugbrain.android.challenges.addition.AdditionUnderTenChallenge
import app.plugbrain.android.challenges.factory.ChallengeFactory
import app.plugbrain.android.challenges.missing.MissingAdditionChallenge
import app.plugbrain.android.challenges.missing.MissingDivisionChallenge
import app.plugbrain.android.challenges.missing.MissingMultiplicationChallenge
import app.plugbrain.android.challenges.missing.MissingSubtractionChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationByElevenChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationByFiveChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationByTenChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationByTwoChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationByZeroOrOneChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationDoubleByDoubleDigitChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationFourByFourDigitChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationSingleByDoubleDigitChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationSingleByThreeDigitChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationSingleByThreeMultipleTenDigitChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationSingleDigitByMultipleTenChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationSingleDigitChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationThreeByFourDigitChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationThreeByThreeDigitChallenge
import app.plugbrain.android.challenges.multiplication.MultiplicationTwoByThreeDigitChallenge
import app.plugbrain.android.challenges.square.SquareChallengeEasyTwoThroughFive
import app.plugbrain.android.challenges.square.SquareChallengeHardElevenThroughTwenty
import app.plugbrain.android.challenges.square.SquareChallengeMediumSixThroughTen
import app.plugbrain.android.challenges.substraction.SubtractFourDigitsChallenge
import app.plugbrain.android.challenges.substraction.SubtractFromSelfChallenge
import app.plugbrain.android.challenges.substraction.SubtractFromZeroChallenge
import app.plugbrain.android.challenges.substraction.SubtractOneDigitChallenge
import app.plugbrain.android.challenges.substraction.SubtractThreeDigitsChallenge
import app.plugbrain.android.challenges.substraction.SubtractThreeFromTwoDigitsChallenge
import app.plugbrain.android.challenges.substraction.SubtractTwoDigitsChallenge
import app.plugbrain.android.challenges.substraction.SubtractTwoDigitsNoBorrowChallenge
import app.plugbrain.android.challenges.substraction.SubtractTwoFromOneDigitChallenge
import app.plugbrain.android.challenges.substraction.SubtractUnderFiveChallenge
import org.koin.dsl.bind
import org.koin.dsl.module

val challengesModule = module {
  single { AdditionPlusZeroOrOneChallenge() } bind Challenge::class
  single { AdditionUnderFiveChallenge() } bind Challenge::class
  single { AdditionUnderTenChallenge() } bind Challenge::class
  single { AdditionOneAndTwoDigitsChallenge() } bind Challenge::class
  single { AdditionTwoDigitsCarryFreeChallenge() } bind Challenge::class
  single { AdditionTwoDigitsWithCarryChallenge() } bind Challenge::class
  single { AdditionThreeDigitsChallenge() } bind Challenge::class
  single { AdditionFourDigitsChallenge() } bind Challenge::class
  single { AdditionFiveDigitsChallenge() } bind Challenge::class

  single { SubtractFromZeroChallenge() } bind Challenge::class
  single { SubtractFromSelfChallenge() } bind Challenge::class
  single { SubtractUnderFiveChallenge() } bind Challenge::class
  single { SubtractOneDigitChallenge() } bind Challenge::class
  single { SubtractTwoFromOneDigitChallenge() } bind Challenge::class
  single { SubtractTwoDigitsNoBorrowChallenge() } bind Challenge::class
  single { SubtractTwoDigitsChallenge() } bind Challenge::class
  single { SubtractThreeFromTwoDigitsChallenge() } bind Challenge::class
  single { SubtractThreeDigitsChallenge() } bind Challenge::class
  single { SubtractFourDigitsChallenge() } bind Challenge::class

  single { MultiplicationByZeroOrOneChallenge() } bind Challenge::class
  single { MultiplicationByTenChallenge() } bind Challenge::class
  single { MultiplicationByTwoChallenge() } bind Challenge::class
  single { MultiplicationByFiveChallenge() } bind Challenge::class
  single { MultiplicationByElevenChallenge() } bind Challenge::class
  single { MultiplicationSingleDigitChallenge() } bind Challenge::class
  single { MultiplicationSingleDigitByMultipleTenChallenge() } bind Challenge::class
  single { MultiplicationSingleByDoubleDigitChallenge() } bind Challenge::class
  single { MultiplicationSingleByThreeMultipleTenDigitChallenge() } bind Challenge::class
  single { MultiplicationSingleByThreeDigitChallenge() } bind Challenge::class
  single { MultiplicationDoubleByDoubleDigitChallenge() } bind Challenge::class
  single { MultiplicationTwoByThreeDigitChallenge() } bind Challenge::class
  single { MultiplicationThreeByThreeDigitChallenge() } bind Challenge::class
  single { MultiplicationThreeByFourDigitChallenge() } bind Challenge::class
  single { MultiplicationFourByFourDigitChallenge() } bind Challenge::class

  single { MissingAdditionChallenge() } bind Challenge::class
  single { MissingSubtractionChallenge() } bind Challenge::class
  single { MissingMultiplicationChallenge() } bind Challenge::class
  single { MissingDivisionChallenge() } bind Challenge::class

  single { SquareChallengeEasyTwoThroughFive() } bind Challenge::class
  single { SquareChallengeMediumSixThroughTen() } bind Challenge::class
  single { SquareChallengeHardElevenThroughTwenty() } bind Challenge::class
  // New generated challenges will be added here, do not remove

  single {
    ChallengeFactory(
      getAll<Challenge>().map { instance ->
        { get(instance::class) }
      },
    )
  }
}
